package com.kgprojects.print;

import ai.djl.Device;
import ai.djl.engine.Engine;

public class DownloadAllEngines
{
	public static void main(String[] args)throws Exception
	{
		for(String str : Engine.getAllEngines())
		{
			try
			{
				System.out.println(str);
				Engine eng = Engine.getEngine(str);
				System.out.println(eng);
				eng.newBaseManager(Device.cpu());
			}
			catch(UnsatisfiedLinkError ue)
			{
				ue.printStackTrace(System.out);
			}
			catch(ExceptionInInitializerError ex)
			{
				ex.printStackTrace(System.out);
			}
			catch(Exception e)
			{
				e.printStackTrace(System.out);
			}
		}
	}
}