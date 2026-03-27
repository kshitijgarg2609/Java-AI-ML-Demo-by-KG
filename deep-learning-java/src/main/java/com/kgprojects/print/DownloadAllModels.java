package com.kgprojects.print;

import java.util.List;
import java.util.Map;

import ai.djl.Application;
import ai.djl.engine.Engine;
import ai.djl.ndarray.NDList;
import ai.djl.repository.MRL;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ModelZoo;

public class DownloadAllModels
{
	public static void main(String[] args)throws Exception
	{
		System.setProperty("DJL_CACHE_DIR", "M:\\DJL_CACHE_DIR");
		for(ModelZoo mz : ModelZoo.listModelZoo())
		{
			System.out.println(mz.toString());
			System.out.println("\t"+mz.getSupportedEngines());
		}
		System.out.println("_______________________________________");
		for(Map.Entry<Application,List<MRL>> ent : ModelZoo.listModels().entrySet())
		{
			System.out.println("Application : "+ent.getKey().toString());
			for(MRL mrl : ent.getValue())
			{
				System.out.println("\t"+mrl.toString());
				System.out.println("\t\t"+mrl.getRepository().getName());
				System.out.println("\t\t"+mrl.getGroupId());
				System.out.println("\t\t"+mrl.getArtifactId());
				try
				{
					Criteria.builder()
					.setTypes(NDList.class, NDList.class)
					.optApplication(ent.getKey())
					.optModelUrls(mrl.toString())
//					.optEngine(mrl.getRepository().getName())
					.optModelName(mrl.getArtifactId())
					.build().downloadModel();
				}
				catch(UnsatisfiedLinkError u)
				{
					u.printStackTrace();
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
			}
		}
		for(String str : Engine.getAllEngines())
		{
			System.out.println(str);
//			Engine eng = Engine.getEngine(str);
//			System.out.println(eng);
//			eng.newBaseManager(Device.cpu());
		}
	}
}