package com.kgprojects.print;

import ai.djl.basicdataset.cv.BananaDetection;
import ai.djl.basicdataset.cv.CocoDetection;
import ai.djl.basicdataset.cv.PikachuDetection;
import ai.djl.basicdataset.cv.classification.CaptchaDataset;
import ai.djl.basicdataset.cv.classification.Cifar10;
import ai.djl.basicdataset.cv.classification.FashionMnist;
import ai.djl.basicdataset.cv.classification.FruitsFreshAndRotten;
import ai.djl.basicdataset.cv.classification.ImageNet;
import ai.djl.basicdataset.cv.classification.Mnist;
import ai.djl.basicdataset.nlp.AmazonReview;
import ai.djl.basicdataset.nlp.CookingStackExchange;
import ai.djl.basicdataset.nlp.GoEmotions;
import ai.djl.basicdataset.nlp.PennTreebankText;
import ai.djl.basicdataset.nlp.StanfordMovieReview;
import ai.djl.basicdataset.nlp.StanfordQuestionAnsweringDataset;
import ai.djl.basicdataset.nlp.TatoebaEnglishFrenchDataset;
import ai.djl.training.util.ProgressBar;

public class DownloadAllDatasets
{
	public static void main(String[] args)throws Exception
	{
		BananaDetection.builder().setSampling(32, true).build().prepare(new ProgressBar());
		CocoDetection.builder().setSampling(32, true).build().prepare(new ProgressBar());
		PikachuDetection.builder().setSampling(32, true).build().prepare(new ProgressBar());
		CaptchaDataset.builder().setSampling(32, true).build().prepare(new ProgressBar());
		Cifar10.builder().setSampling(32, true).build().prepare(new ProgressBar());
		FashionMnist.builder().setSampling(32, true).build().prepare(new ProgressBar());
		FruitsFreshAndRotten.builder().setSampling(32, true).build().prepare(new ProgressBar());
		ImageNet.builder().setSampling(32, true).build().prepare(new ProgressBar());
		Mnist.builder().setSampling(32, true).build().prepare(new ProgressBar());
		AmazonReview.builder().setSampling(32, true).build().prepare(new ProgressBar());
		CookingStackExchange.builder().build().prepare(new ProgressBar());
		GoEmotions.builder().setSampling(32, true).build().prepare(new ProgressBar());
		PennTreebankText.builder().setSampling(32, true).build().prepare(new ProgressBar());
		StanfordMovieReview.builder().setSampling(32, true).build().prepare(new ProgressBar());
		StanfordQuestionAnsweringDataset.builder().setSampling(32, true).build().prepare(new ProgressBar());
		TatoebaEnglishFrenchDataset.builder().setSampling(32, true).build().prepare(new ProgressBar());
	}
}