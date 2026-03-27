package ai.djl.tensorflow.engine;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.commons.lang3.SystemUtils;

import ai.djl.Device;
import ai.djl.Model;
import ai.djl.engine.EngineProvider;
import ai.djl.tensorflow.engine.TfEngineProvider;
import ai.djl.tensorflow.engine.TfModel;

public class TensorTest
{
	public static void main(String[] args)throws Exception
	{
		Path path = Paths.get(SystemUtils.USER_DIR
				,"TestModels"
				,"facenet-pytorch"
				,"20180408-102900"
				,"20180402-114759-vggface2.pt"
				);
		EngineProvider tf = new TfEngineProvider();
		TfModel mod = new TfModel("",Device.cpu());
		mod.load(path);
//		for(String str : mod.getArtifactNames())
//		{
//			System.out.println(str);
//		}
		
	}
}