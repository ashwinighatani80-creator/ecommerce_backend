package com.ecommerce.flipcart.exception;

public class ResourceNotFoundException extends  RuntimeException
{
   public ResourceNotFoundException(String message)
    {
        super(message);
    }
}
