package com.kgprojects.test;

import java.io.IOException;

import ai.djl.Application;
import ai.djl.MalformedModelException;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.output.DetectedObjects;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ModelNotFoundException;
import ai.djl.training.util.ProgressBar;

public class TestONNX
{
	public static void main(String[] args) throws Exception
	{
		Criteria<Image, DetectedObjects> criteria =
		        Criteria.builder()
		                .optApplication(Application.CV.OBJECT_DETECTION)
		                .setTypes(Image.class, DetectedObjects.class)
		                .optEngine("OnnxRuntime")
		                .optProgress(new ProgressBar())
		                .build();
		criteria.loadModel();
	}
}