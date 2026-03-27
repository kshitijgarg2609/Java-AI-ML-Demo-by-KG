package com.kgprojects.print;

import java.util.Scanner;

import ai.djl.ndarray.NDList;
import ai.djl.repository.zoo.Criteria;
import ai.djl.training.util.ProgressBar;

public class DownloadSpecificMRL
{
	public static void main(String[] args)throws Exception
	{
		System.out.println("Enter MRL");
		Scanner sc = new Scanner(System.in);
		String url = sc.next();
		sc.close();
		Criteria.builder()
		.setTypes(NDList.class, NDList.class)
		.optModelUrls(url)
		.optProgress(new ProgressBar())
//		.optEngine(mrl.getRepository().getName())
//		.optModelName(mrl.getArtifactId())
		.build().downloadModel();;
	}
}