package com.kgprojects.pretrained.ultralytics.yolo;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.SystemUtils;

import ai.djl.Application;
import ai.djl.inference.Predictor;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.ImageFactory;
import ai.djl.modality.cv.output.DetectedObjects;
import ai.djl.modality.cv.transform.Resize;
import ai.djl.modality.cv.transform.ToTensor;
import ai.djl.modality.cv.translator.YoloV8Translator;
import ai.djl.modality.cv.translator.YoloV8TranslatorFactory;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.training.util.ProgressBar;

public class UltralyticsYoloModel11XObjectDetection
{
	public static void main(String[] args)throws Exception
	{
		Path path = Paths.get(SystemUtils.USER_DIR
				,"models"
				,"pretrained"
				,"ultralytics"
				,"yolo11"
				,"objectdetection"
				,"yolo11x.torchscript"
//				,"yolo11x.pt"
				);
		System.out.println(YoloV8Translator.builder().optApplyRatio(true)
		.setImageSize(640, 640)
		.addTransform(new Resize(640, 640))
		.optApplyRatio(true)
		.addTransform(new ToTensor())
		.optThreshold(0.6f).build());
		
		System.out.println(path);
		Criteria<Image, DetectedObjects> criteria =
                Criteria.builder()
                        .setTypes(Image.class, DetectedObjects.class)
                        .optApplication(Application.CV.OBJECT_DETECTION)
                        .optModelPath(path)
                        .optTranslator(YoloV8Translator.builder()
                        		.optApplyRatio(true)
                        		.setImageSize(640, 640)
                        		.addTransform(new Resize(640, 640))
                        		.optApplyRatio(true)
                        		.addTransform(new ToTensor())
                        		.optThreshold(0.6f).build())
                        .optEngine("PyTorch")
                        .optModelPath(path)
//                        .optTranslatorFactory(new YoloV8TranslatorFactory())
                        .optProgress(new ProgressBar())
                        .build();
		ZooModel<Image, DetectedObjects> model = criteria.loadModel();
		System.out.println(model);
		Predictor<Image, DetectedObjects> predictor = model.newPredictor();
		File output = Paths.get(SystemUtils.USER_DIR, "output").toFile();
		for(File content : output.listFiles())
		{
			FileUtils.delete(content);
		}
		
		for(File imgFile : Paths.get(SystemUtils.USER_DIR, "input","yolo11objectdetection")
				.toFile().listFiles())
		{
			System.out.println(imgFile.getAbsolutePath());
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