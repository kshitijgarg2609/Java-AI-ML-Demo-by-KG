package com.kgprojects.ds;

import java.io.IOException;

import ai.djl.ndarray.NDManager;
import ai.djl.training.dataset.RandomAccessDataset;
import ai.djl.training.dataset.Record;
import ai.djl.translate.TranslateException;
import ai.djl.util.Progress;

public class TestRandomAccess extends RandomAccessDataset {

	

	public TestRandomAccess(BaseBuilder<?> builder) {
		super(builder);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void prepare(Progress progress) throws IOException, TranslateException {
		// TODO Auto-generated method stub

	}

	@Override
	public Record get(NDManager manager, long index) throws IOException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected long availableSize() {
		// TODO Auto-generated method stub
		return 0;
	}

}
