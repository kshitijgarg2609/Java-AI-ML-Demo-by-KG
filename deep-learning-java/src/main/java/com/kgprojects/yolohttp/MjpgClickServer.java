package com.kgprojects.yolohttp;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

import javax.imageio.ImageIO;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.opencv.opencv_java;
import org.opencv.core.Mat;
import org.opencv.highgui.HighGui;
import org.opencv.videoio.VideoCapture;

import fi.iki.elonen.NanoHTTPD;
import fi.iki.elonen.NanoHTTPD.Response.Status;

public class MjpgClickServer extends NanoHTTPD
{
	static
	{
		Loader.load(opencv_java.class);
	}
	private VideoCapture videoCapture;
	public MjpgClickServer()
	{
		this(80,0);
	}
	public MjpgClickServer(int port,int cam)
	{
		super(port);
		boolean flg=true;
		videoCapture = new VideoCapture();
		videoCapture.open(cam);
//		for(int i=0;flg && i<10;i++)
//		{
//			try
//			{
//				videoCapture.open(i);
//				if(captureMat()!=null)
//				{
//					flg=false;
//					continue;
//				}
//			}
//			catch(Exception ex)
//			{
//			}
//			videoCapture.release();
//		}
	}

	@Override
	public Response serve(IHTTPSession session)
	{
		PipedInputStream pipedInputStream = new PipedInputStream();
		(new Thread(new Runnable()
		{
			@Override
			public void run()
			{
				try
				{
					PipedOutputStream pipedOutputStream = new PipedOutputStream(pipedInputStream);
					boolean flg=true;
					while(flg)
					{
//						byte img[] = captureByteWithoutException();
						byte img[] = YoloModelModule.getInstance().detect(captureByteWithoutException());
						if(img==null)
						{
							continue;
						}
						pipedOutputStream.write(("--frame\r\n").getBytes());
						pipedOutputStream.write(("Content-Type: image/jpeg\r\n").getBytes());
						pipedOutputStream.write(("Content-Length: " + img.length + "\r\n\r\n").getBytes());
						pipedOutputStream.write(img);
						pipedOutputStream.write("\r\n".getBytes());
						pipedOutputStream.flush();
					}
					pipedOutputStream.close();
				}
				catch(Exception ex)
				{
					ex.printStackTrace();
				}
			}
		})).start();
		return newChunkedResponse(Status.OK, "multipart/x-mixed-replace; boundary=frame", pipedInputStream);
	}
	public Mat captureMat()
	{
		Mat mat = new Mat();
		if(videoCapture.grab())
		{
			videoCapture.retrieve(mat);
		}
		else
		{
			return null;
		}
		return mat;
	}
	public BufferedImage captureBufferedImage()
	{
		return (BufferedImage) (HighGui.toBufferedImage(captureMat()));
	}
	public byte[] captureByteWithoutException()
	{
		byte arr[] = null;
		try
		{
			arr=captureByte();
		}
		catch(Exception ex)
		{
			
		}
		return arr;
	}
	public byte[] captureByte()throws Exception
	{
		OutputStream os = new ByteArrayOutputStream();
		ImageIO.write(captureBufferedImage(), "jpg", os);
		byte img[] = ((ByteArrayOutputStream) os).toByteArray();
		os.close();
		return img;
	}
	public InputStream captureInputStream()throws Exception
	{
		return new ByteArrayInputStream(captureByte());
	}
}