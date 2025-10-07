package com.edu.uptc.handlingBikes.interfaces;

import com.edu.uptc.handlingBikes.enums.ETypeFile;

public interface IActionsFile {
	public void loadFile(ETypeFile eTypeFile);
	public void dumpFile(ETypeFile eTypeFile);
}