package com.kgprojects.modelTester;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.commons.lang3.SystemUtils;
import org.tensorflow.TensorFlow;

import ai.djl.Application;
import ai.djl.ndarray.NDList;
import ai.djl.repository.zoo.Criteria;
import ai.djl.tensorflow.engine.TfModel;

public class LoadFaceModel
{
	public static void main(String[] args)throws Exception
	{
		Path path = Paths.get(SystemUtils.USER_DIR
				,"TestModels"
				,"facenet-pytorch"
				,"20180408-102900-casia-webface.pt"
				);
		System.out.println(path.toFile().exists());
//		TfModel
		//D:\KGProjects\Eclipse\java\main\deep-learning-java\TestModels\Facenet\20180408-102900
		Criteria.builder()
		.optApplication(Application.CV.ANY)
		.setTypes(NDList.class, NDList.class)
		.optEngine("PyTorch")
		.optModelPath(path)
//		.optModelName("20180408-102900")
		.build().loadModel();
		
	}
}