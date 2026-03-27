package com.kgprojects.print;

import java.util.List;
import java.util.Map;

import ai.djl.Application;
import ai.djl.repository.MRL;
import ai.djl.repository.zoo.ModelZoo;

public class PrintAllMRLs
{
	public static void main(String[] args)throws Exception
	{
		for(Map.Entry<Application,List<MRL>> ent : ModelZoo.listModels().entrySet())
		{
			System.out.println("Application : "+ent.getKey().toString());
			for(MRL mrl : ent.getValue())
			{
				System.out.println("\t"+mrl.toString());
				System.out.println("\t\t"+mrl.getRepository().getName());
				System.out.println("\t\t"+mrl.getGroupId());
				System.out.println("\t\t"+mrl.getArtifactId());
			}
		}
		for(ModelZoo mz : ModelZoo.listModelZoo())
		{
			System.out.println(mz);
		}
	}
}