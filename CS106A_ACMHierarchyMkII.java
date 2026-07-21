/**
 * File: CS106A_ACMHierarchyMkII.java
 * ----------------------------
 * This Java program draws a partial version of the 
 * acm.program class hierarchy diagram. ACM stands for 
 * Association for Computing Machinery; It's where most
 * the methods I work with come from.
 * 
 */

import acm.program.*;
import acm.graphics.*;


public class CS106A_ACMHierarchyMkII extends GraphicsProgram
{	
	public void run()
	{ 
		double x = getWidth() / 2;
		double y = getHeight() / 2;
		//GPoint pt = new GPoint(x,y);
		//HierarchyBox programParent = new HierarchyBox(ACMClassEnums.PROGRAM, pt);
		GRect test = new GRect(x,y, 10,10);
		//add(test);
		HierarchyBox programParent = new HierarchyBox(ACMClassEnums.PROGRAM, x,y);
		add(programParent.frame);
		add(programParent.label);
		
		
		programParent.createChildren(
				ACMClassEnums.GRAPHICS_PROGRAM,
				ACMClassEnums.CONSOLE_PROGRAM,
				ACMClassEnums.DIALOG_PROGRAM
		);
		
	}
}