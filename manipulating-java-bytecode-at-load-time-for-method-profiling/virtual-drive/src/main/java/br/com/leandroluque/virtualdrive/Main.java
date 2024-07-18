package br.com.leandroluque.virtualdrive;

import br.com.leandroluque.virtualdrive.domain.File;
import br.com.leandroluque.virtualdrive.domain.FileSystemItem;
import br.com.leandroluque.virtualdrive.domain.Folder;
import br.com.leandroluque.virtualdrive.domain.Test1;

public class Main {
	public static void main(String[] args) {
		System.out.println("Entering main class");
		//Test1.testmethod1();
		Folder root = new Folder("root");
		Folder opt = root.newFolder("opt");
		Folder homebrew = opt.newFolder("homebrew");
		Folder lib = homebrew.newFolder("lib");
		File libboost_regex = lib.newFile("libboost_regex.dylib", 49/(1024*1024));

		System.out.println(libboost_regex.getPathFromRoot().stream().map(FileSystemItem::getName).reduce("", (a, b) -> a + "/" + b));
	}
}
