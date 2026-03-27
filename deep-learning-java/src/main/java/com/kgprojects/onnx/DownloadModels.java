package com.kgprojects.onnx;

import java.io.File;
import java.net.URI;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.SystemUtils;

public class DownloadModels
{
	public static void main(String[] args)throws Exception
	{
		File onnx = Paths.get(SystemUtils.USER_DIR,"models","pretrained","onnx").toFile();
		if(!onnx.exists())
		{
			onnx.mkdir();
		}
		Map<File, String> map = new HashMap<>();
		map.put(Paths.get(onnx.getAbsolutePath(), "arcface", "LResNet100E-IR").toFile(), 
				"https://github.com/onnx/models/raw/refs/heads/main/validated/vision/body_analysis/arcface/model/arcfaceresnet100-8.onnx");
		for(Map.Entry<File, String> ent : map.entrySet())
		{
			System.out.println("___________________________________________________________________________");
			File ff = new File(ent.getKey(),ent.getValue().substring(ent.getValue().lastIndexOf('/')+1));
			System.out.println("Downloading : "+ent.getValue());
			System.out.println("Downloading"+" : "+ent.getValue());
			if(!ff.exists())
			{
				ff.getParentFile().mkdirs();
				FileUtils.copyURLToFile(URI.create(ent.getValue()).toURL(), ff);
				System.out.println("Downloaded !!!");
			}
			else
			{
				System.out.println("Already Downloaded !!!");
			}
			System.out.println("___________________________________________________________________________");
		}
	}
}