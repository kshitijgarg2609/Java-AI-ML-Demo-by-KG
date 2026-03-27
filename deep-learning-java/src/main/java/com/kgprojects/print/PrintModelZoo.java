package com.kgprojects.print;

import java.util.List;
import java.util.Map;

import ai.djl.Application;
import ai.djl.repository.MRL;
import ai.djl.repository.zoo.DefaultModelZoo;
import ai.djl.repository.zoo.ModelLoader;
import ai.djl.repository.zoo.ModelZoo;

public class PrintModelZoo
{
	public static void main(String[] args)throws Exception
	{
		for(ModelZoo mz : ModelZoo.listModelZoo())
		{
			System.out.println(mz.toString());
			for(ModelLoader ml : mz.getModelLoaders())
			{
				System.out.println("\t"+ml);
			}
		}
	}
}