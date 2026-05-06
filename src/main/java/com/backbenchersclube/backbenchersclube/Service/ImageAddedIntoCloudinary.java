package com.backbenchersclube.backbenchersclube.Service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
public class ImageAddedIntoCloudinary
{
    private final Cloudinary cloudinary;

    ImageAddedIntoCloudinary(Cloudinary cloudinary)
    {
        this.cloudinary = cloudinary;


    }
    public String uploadImageCloudinary(MultipartFile file)
    {
        try
        {
            Map clodinaryResponse = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.asMap("folder", "products"));
            System.out.println("Image uploaded: " + clodinaryResponse);
            return clodinaryResponse.get("secure_url").toString();
        }
        catch(Exception e)
        {
            throw new RuntimeException("File upload failed", e);
        }


    }

}
