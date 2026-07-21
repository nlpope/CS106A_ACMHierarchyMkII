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
	
	private HierarchyBox parentBox;
	private HierarchyBox[] rectArray; 
	
	public void run()
	{ 
		double x = getWidth() / 2;
		double y = getHeight() / 2;
		GPoint pt = new GPoint(x,y);
		HierarchyBox programParent = new HierarchyBox(ACMClassEnums.PROGRAM, pt);
		
		programParent.createChildren(
				ACMClassEnums.GRAPHICS_PROGRAM,
				ACMClassEnums.CONSOLE_PROGRAM,
				ACMClassEnums.DIALOG_PROGRAM
		);
	}
	
	
	/*
	private void createBox(ACMClassEnums classType)
	{
		if (classType.parent == true) { createParentBox(classType); }
		else { createChildBox(classType); }
	}

	
	private void createParentBox(ACMClassEnums classType)
	{
		double x = (getWidth() / 2) - (BOX_WIDTH / 2);
		double y = (getHeight() / 2) - (BOX_HEIGHT / 2);
		GPoint gPoint = new GPoint(x,y);
		
		currentBox = new HierarchyBox(.classType);
		currentBox.createBox(classType, gPoint);
		
		
		PARENT_ANCHOR_POINT = new GPoint(
				currentBox.getX() + currentBox.getWidth() / 2,
				currentBox.getY() + currentBox.getHeight()
		);
		
		GLabel classLabel = new GLabel(
				acmClass.name, 
				currentBox.getX() + (currentBox.getWidth() / 2), 
				currentBox.getY() + (currentBox.getHeight() / 2)		
		);	
		
		add(currentBox);
		add(classLabel);
		rectArray[0] = currentBox;
	}
	
	
	private void createChildBox(ACMClassEnums acmClass)
	{
		int i = rectArray.length + 1;
		String className;
		double x;
		double y = PARENT_ANCHOR_POINT.getY() + BOX_HEIGHT;
		
		switch (acmClass) {
		case GRAPHICS_PROGRAM: 
			x = (PARENT_ANCHOR_POINT.getX() - (BOX_WIDTH * 1.5)) - PADDING;
			className = acmClass.name;
			break;
			
		case CONSOLE_PROGRAM:
			x = (PARENT_ANCHOR_POINT.getX() - BOX_WIDTH / 2) - PADDING;
			className = acmClass.name;
			break;
			
		case DIALOG_PROGRAM:
			x = (PARENT_ANCHOR_POINT.getX() - BOX_WIDTH / 2) - PADDING;
			className = acmClass.name;
			break;
			
		default: 
			x = 0; 
			className = acmClass.name;
			break;
		}
		
		currentBox = new GRect(
				x,
				y,
				BOX_WIDTH,
				BOX_HEIGHT
		);
		
		
		
		GLabel classLabel = new GLabel(
				className,
				currentBox.getX() + (currentBox.getWidth() / 2),
				currentBox.getY() + (currentBox.getHeight() / 2)
		);
		
		add(currentBox);
		add(classLabel);
		rectArray[i] = currentBox;
		connect(currentBox, rectArray[0]);
	}
	
	
	private void connect(GRect child, GRect toParent)
	{
		GLine connectorLine = new GLine(
			0,
			0,
			0,
			0
		);
		
		add(connectorLine);
	}
	*/
}