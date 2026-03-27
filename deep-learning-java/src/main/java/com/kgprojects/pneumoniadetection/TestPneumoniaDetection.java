package com.kgprojects.pneumoniadetection;

import java.net.URI;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

import ai.djl.Application;
import ai.djl.Device;
import ai.djl.inference.Predictor;
import ai.djl.modality.Classifications;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.ImageFactory;
import ai.djl.modality.cv.translator.ImageClassificationTranslator;
import ai.djl.modality.cv.util.NDImageUtils;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.translate.Translator;

public class TestPneumoniaDetection
{
	public static void main(String[] args)throws Exception
	{
		Path modelPath = Paths.get(System.getProperty("user.dir")
		, "models", "pneumonia-detection-model","saved_model");
//		Path modelPath = Paths.get(System.getProperty("user.dir")
//				, "models", "pneumonia-detection-model","saved_model.zip");
		URI uri = modelPath.toUri();
//		uri = URI.create(String.format("%s?model_name=%s", uri.toString(), "saved_model/saved_model.pb"));
		System.out.println(uri);

		System.out.println(modelPath);
		Translator<Image, Classifications> translator =
                ImageClassificationTranslator.builder()
                        .addTransform(a -> NDImageUtils.toTensor(NDImageUtils.resize(a, 224)))
                        .optSynset(Arrays.asList("Normal", "Pneumonia"))
                        .build();
		Criteria<Image, Classifications> criteria =
                Criteria.builder()
                
                        .setTypes(Image.class, Classifications.class)
                        .optApplication(Application.CV.ANY)
//                        .optModelPath(modelPath)
                        .optModelName("saved_model")
//                        .optApplication(Application.CV.IMAGE_CLASSIFICATION)
                        .optEngine("TensorFlow")
                        .optModelUrls(uri.toString())
                        .optTranslator(translator)
//                        .optDevice(Device.gpu())
                        .build();
		System.out.println(criteria.toString());
		ZooModel<Image, Classifications> model = criteria.loadModel();
		Predictor<Image, Classifications> predictor = model.newPredictor();
		Image image = ImageFactory.getInstance()
				.fromUrl("https://djl-ai.s3.amazonaws.com/resources/images/chest_xray.jpg");
		Classifications result = predictor.predict(image);
		System.out.println(result.toJson());
	}
}