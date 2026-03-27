package com.kgprojects.yolotest;

import java.net.URI;

import org.apache.commons.io.IOUtils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

public class YAMLPrintSynset
{
	public static void main(String[] args)throws Exception
	{
		ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
		byte ydata[] = IOUtils.toByteArray(URI.create("https://raw.githubusercontent.com/ultralytics/ultralytics/refs/heads/main/ultralytics/cfg/datasets/coco.yaml"));
//		String yamltxt = new String(ydata,0,ydata.length);
		JsonNode root = mapper.readTree(ydata);
		for(JsonNode ch : root.findValue("names"))
		{
			System.out.println(ch.asText());
		}
		
	}
}