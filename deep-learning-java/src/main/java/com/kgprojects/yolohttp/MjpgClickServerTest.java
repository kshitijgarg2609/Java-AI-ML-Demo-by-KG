package com.kgprojects.yolohttp;

import java.util.Scanner;

public class MjpgClickServerTest
{
	public static void main(String[] args)throws Exception
	{
		YoloModelModule.getInstance();
		System.out.println("START PORT 80");
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER CAM NUMBER");
		MjpgClickServer server = new MjpgClickServer(80, sc.nextInt());
		sc.close();
		server.start();
		while(server.isAlive())
		{
			
		}
		//-Djavacpp.platform.custom -Djavacpp.platform.host
		System.out.println("STOP");
	}
}