package com.kgprojects.yolotest;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.file.Paths;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.SystemUtils;

import ai.djl.Application;
import ai.djl.inference.Predictor;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.ImageFactory;
import ai.djl.modality.cv.output.DetectedObjects;
import ai.djl.modality.cv.translator.YoloV8TranslatorFactory;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.training.util.ProgressBar;

public class YoloLoadModel
{
	public static void main(String[] args)throws Exception
	{
		Criteria<Image, DetectedObjects> criteria =
                Criteria.builder()
                        .setTypes(Image.class, DetectedObjects.class)
                        .optApplication(Application.CV.OBJECT_DETECTION)
                        .optModelUrls("djl://ai.djl.pytorch/yolo11n")
                        .optTranslatorFactory(new YoloV8TranslatorFactory())
                        .optProgress(new ProgressBar())
                        .build();
		ZooModel<Image, DetectedObjects> model = criteria.loadModel();
		Predictor<Image, DetectedObjects> predictor = model.newPredictor();
		
		File output = Paths.get(SystemUtils.USER_DIR, "output").toFile();
		for(File content : output.listFiles())
		{
			FileUtils.delete(content);
		}
		
		for(File imgFile : Paths.get(SystemUtils.USER_DIR, "input","yolo11objectdetection")
				.toFile().listFiles())
		{
			Image image = ImageFactory.getInstance().fromFile(imgFile.toPath());
			DetectedObjects result = predictor.predict(image);
			System.out.println(result);
			image.drawBoundingBoxes(result);
			OutputStream os = new FileOutputStream(new File(output,imgFile.getName()));
			image.save(os, "png");
			os.close();
		}
	}
}