package com.kgprojects.test;

import java.net.URI;

import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Response;
import software.amazon.awssdk.services.s3.model.S3Object;

public class S3Test
{
	public static void main(String[] args)throws Exception
	{
		S3Client s3 = S3Client.builder()
                .endpointOverride(URI.create("https://djl-ai.s3.amazonaws.com"))
                .region(Region.AWS_GLOBAL)
                .forcePathStyle(true)
                .build();

        ListObjectsV2Request req = ListObjectsV2Request.builder()
                .bucket("djl-ai")
                .build();

        ListObjectsV2Response res = s3.listObjectsV2(req);

        for (S3Object obj : res.contents()) {
            System.out.println(obj.key());
        }
	}
}