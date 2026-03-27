package com.kgprojects.print;

import ai.djl.ndarray.NDList;
import ai.djl.repository.zoo.Criteria;
import ai.djl.training.util.ProgressBar;

public class DownloadSpecificMRLList
{
	public static void main(String[] args)throws Exception
	{
		String arr[] = new String[] {
				"djl://ai.djl.pytorch/yolo11n-seg",
				"djl://ai.djl.pytorch/ssd",
				"djl://ai.djl.pytorch/yolo11n-pose",
				"djl://ai.djl.pytorch/yolov8s-worldv2",
				"djl://ai.djl.pytorch/Human-Action-Recognition-VIT-Base-patch16-224",
				"djl://ai.djl.pytorch/distilbert",
				
		};
		for(String url : arr)
		{
			Criteria.builder()
			.setTypes(NDList.class, NDList.class)
			.optModelUrls(url)
			.optProgress(new ProgressBar())
			.build().downloadModel();
		}
	}
}