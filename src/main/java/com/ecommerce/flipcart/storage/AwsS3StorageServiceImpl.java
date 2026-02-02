//package com.ecommerce.flipcart.storage;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Profile;
//import org.springframework.core.io.InputStreamResource;
//import org.springframework.core.io.Resource;
//import org.springframework.core.io.UrlResource;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//import software.amazon.awssdk.core.ResponseBytes;
//import software.amazon.awssdk.core.sync.RequestBody;
//import software.amazon.awssdk.services.s3.S3Client;
//import software.amazon.awssdk.services.s3.S3Utilities;
//import software.amazon.awssdk.services.s3.model.*;
//
//import java.io.IOException;
//import java.net.MalformedURLException;
//import java.net.URI;
//import java.time.LocalDate;
//import java.util.List;
//import java.util.UUID;
//
//@Service
//@Profile("prod") // active only in prod profile
//public class AwsS3StorageServiceImpl implements StorageService {
//
//    private static final Logger log = LoggerFactory.getLogger(AwsS3StorageServiceImpl.class);
//
//    private final S3Client s3Client;
//    private final S3Utilities s3Utilities;
//
//    private final String bucket;
//    private final String region;
//    private final boolean makePublic;
//    private final String baseUrl;
//
//    public AwsS3StorageServiceImpl(
//            S3Client s3Client,
//            @Value("${storage.s3.bucket}") String bucket,
//            @Value("${storage.s3.region}") String region,
//            @Value("${storage.s3.make-public:true}") boolean makePublic,
//            @Value("${storage.s3.base-url:}") String baseUrl
//    ) {
//        this.s3Client = s3Client;
//        this.s3Utilities = s3Client.utilities();
//        this.bucket = bucket;
//        this.region = region;
//        this.makePublic = makePublic;
//        this.baseUrl = baseUrl != null ? baseUrl.trim() : "";
//    }
//
//    @Override
//    public List<String> loadAll() {
//        return List.of();
//    }
//
//    @Override
//    public String store(MultipartFile file) {
//        try {
//            if (file == null || file.isEmpty()) {
//                throw new IllegalArgumentException("File is empty");
//            }
//
//            String originalName = file.getOriginalFilename();
//            String ext = (originalName != null && originalName.contains(".")) ?
//                    originalName.substring(originalName.lastIndexOf('.')).toLowerCase() : ".jpg";
//
//            String key = String.format("uploads/%s/%s%s", LocalDate.now(), UUID.randomUUID(), ext);
//
//            String contentType = file.getContentType() != null ? file.getContentType() : "application/octet-stream";
//
//            PutObjectRequest putRequest = PutObjectRequest.builder()
//                    .bucket(bucket)
//                    .key(key)
//                    .contentType(contentType)
//                    .build();
//
//            s3Client.putObject(putRequest, RequestBody.fromInputStream(file.getInputStream(), file.getSize()));
//
//            String url = buildUrlFromKey(key);
//            log.info("Uploaded file to S3: {}", url);
//            return url;
//
//        } catch (IOException ioe) {
//            throw new RuntimeException("Failed to read uploaded file", ioe);
//        } catch (S3Exception se) {
//            throw new RuntimeException("Failed to upload file to S3: " + se.awsErrorDetails().errorMessage(), se);
//        }
//    }
//
//    @Override
//    public Resource load(String fileName) {
//        try {
//            if (fileName == null) return null;
//
//            if (isFullUrl(fileName) && makePublic) {
//                return new UrlResource(URI.create(fileName));
//            }
//
//            if (makePublic && !baseUrl.isBlank()) {
//                return new UrlResource(URI.create(buildUrlFromKey(fileName)));
//            }
//
//            GetObjectRequest getReq = GetObjectRequest.builder()
//                    .bucket(bucket)
//                    .key(fileName)
//                    .build();
//
//            ResponseBytes<GetObjectResponse> objectBytes = s3Client.getObjectAsBytes(getReq);
//            return new InputStreamResource(objectBytes.asInputStream());
//
//        } catch (MalformedURLException e) {
//            throw new RuntimeException("Invalid file URL: " + fileName, e);
//        } catch (NoSuchKeyException e) {
//            log.warn("File not found on S3: {}", fileName);
//            return null;
//        }
//    }
//
//    //    @Override
////    public void delete(String fileNameOrUrl) {
////        try {
////            if (fileNameOrUrl == null || fileNameOrUrl.isBlank()) return;
////
////            String key = isFullUrl(fileNameOrUrl) ? extractKeyFromUrl(fileNameOrUrl) : fileNameOrUrl;
////
////            DeleteObjectRequest delete = DeleteObjectRequest.builder()
////                    .bucket(bucket)
////                    .key(key)
////                    .build();
////
////            s3Client.deleteObject(delete);
////            log.info("Deleted S3 object: {}", key);
////
////        } catch (NoSuchKeyException e) {
////            log.warn("Object to delete not found: {}", fileNameOrUrl);
////        }
////    }
//    @Override
//    public boolean delete(String fileNameOrUrl) {
//        try {
//            if (fileNameOrUrl == null || fileNameOrUrl.isBlank()) return false;
//
//            String key = isFullUrl(fileNameOrUrl) ? extractKeyFromUrl(fileNameOrUrl) : fileNameOrUrl;
//
//            DeleteObjectRequest delete = DeleteObjectRequest.builder()
//                    .bucket(bucket)
//                    .key(key)
//                    .build();
//
//            s3Client.deleteObject(delete);
//            log.info("Deleted S3 object: {}", key);
//            return true;
//        } catch (NoSuchKeyException e) {
//            log.warn("Object to delete not found: {}", fileNameOrUrl);
//            return false;
//        } catch (Exception e) {
//            log.error("Error deleting S3 object: {}", fileNameOrUrl, e);
//            return false;
//        }
//    }
//
//    /* ---------------- helper methods ---------------- */
//
//    private boolean isFullUrl(String value) {
//        return value.startsWith("http://") || value.startsWith("https://");
//    }
//
//    private String buildUrlFromKey(String key) {
//        if (!baseUrl.isBlank()) {
//            String cleanedBase = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
//            return cleanedBase + "/" + key;
//        }
//        return String.format("https://%s.s3.%s.amazonaws.com/%s", bucket, region, key);
//    }
//
//    private String extractKeyFromUrl(String url) {
//        try {
//            URI uri = URI.create(url);
//            String path = uri.getPath();
//            if (path.startsWith("/")) path = path.substring(1);
//            if (path.startsWith(bucket + "/")) {
//                path = path.substring(bucket.length() + 1);
//            }
//            return path;
//        } catch (Exception e) {
//            return url; // fallback
//        }
//    }
//}
