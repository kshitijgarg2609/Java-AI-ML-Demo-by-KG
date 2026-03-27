package com.kgprojects.yolohttp;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.commons.lang3.SystemUtils;

import ai.djl.Application;
import ai.djl.MalformedModelException;
import ai.djl.inference.Predictor;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.ImageFactory;
import ai.djl.modality.cv.output.DetectedObjects;
import ai.djl.modality.cv.transform.Resize;
import ai.djl.modality.cv.transform.ToTensor;
import ai.djl.modality.cv.translator.YoloV8Translator;
import ai.djl.modality.cv.translator.YoloV8TranslatorFactory;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ModelNotFoundException;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.training.util.ProgressBar;
import lombok.Getter;

public class YoloModelModule
{
	@Getter
	private static YoloModelModule instance = new YoloModelModule();
	@Getter
	private Criteria<Image, DetectedObjects> criteria;
//	@Getter
	private ZooModel<Image, DetectedObjects> model;
//	@Getter
	private Predictor<Image, DetectedObjects> predictor;
	private YoloModelModule()
	{
		try
		{
//			System.setProperty("ai.djl.default_engine","OnnxRuntime");
			criteria = Criteria.builder()
	                        .setTypes(Image.class, DetectedObjects.class)
	                        .optApplication(Application.CV.OBJECT_DETECTION)
	                        .optModelUrls("djl://ai.djl.pytorch/yolo11n")
	                        .optTranslatorFactory(new YoloV8TranslatorFactory())
	                        .optProgress(new ProgressBar())
	                        .build();
			model = criteria.loadModel();
			predictor = model.newPredictor();
			
//			Path path = Paths.get(SystemUtils.USER_DIR
//					,"models"
//					,"pretrained"
//					,"ultralytics"
//					,"yolo11"
//					,"objectdetection"
//					,"yolo11n.onnx"
//					,"yolo11x.pt"
//					);
//			System.out.println(YoloV8Translator.builder().optApplyRatio(true)
//			.setImageSize(640, 640)
//			.addTransform(new Resize(640, 640))
//			.optApplyRatio(true)
//			.addTransform(new ToTensor())
//			.optThreshold(0.6f).build());
//			
//			System.out.println(path);
//			criteria =
//	                Criteria.builder()
//	                        .setTypes(Image.class, DetectedObjects.class)
//	                        .optApplication(Application.CV.OBJECT_DETECTION)
//	                        .optModelPath(path)
//	                        .optTranslator(YoloV8Translator.builder()
//	                        		.optApplyRatio(true)
//	                        		.setImageSize(640, 640)
//	                        		.addTransform(new Resize(640, 640))
//	                        		.optApplyRatio(true)
//	                        		.addTransform(new ToTensor())
//	                        		.optThreshold(0.6f).build())
//	                        .optEngine("OnnxRuntime")
//	                        .optModelPath(path)
//	                        .optProgress(new ProgressBar())
//	                        .build();
//			model = criteria.loadModel();
//			System.out.println(model);
//			predictor = model.newPredictor();
		} catch (ModelNotFoundException | MalformedModelException | IOException e)
		{
			e.printStackTrace();
		}
	}
	public byte[] detect(byte img[])throws Exception
	{
//		PipedInputStream detectImg_in = new PipedInputStream();
//		PipedOutputStream jpg_out = new PipedOutputStream(detectImg_in);
//		ImageIO.write(img, "jpg", jpg_out);
		InputStream detectImg_in = new ByteArrayInputStream(img);
		Image image = ImageFactory.getInstance().fromInputStream(detectImg_in);
		detectImg_in.close();
		DetectedObjects result = predictor.predict(image);
		image.drawBoundingBoxes(result);
		ByteArrayOutputStream os = new ByteArrayOutputStream();
		image.save(os, "jpg");
		byte arr[] = os.toByteArray();
		os.close();
		return arr;
	}
}