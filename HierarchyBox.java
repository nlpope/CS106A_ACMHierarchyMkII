import acm.program.*;
import acm.graphics.*;

public class HierarchyBox extends GraphicsProgram
{
	/*
	problem of not appearing on screen resolved w making
	frame and label below public
	 * */
	public static final int BOX_WIDTH = 30;
	public static final int BOX_HEIGHT = 15;
	public static final int PADDING = 20;
	private ACMClassEnums[] children = {};
	public GRect frame;
	public GLabel label;
	private boolean hasAParent = false;
	
	//public HierarchyBox(ACMClassEnums classType, GPoint atPoint)
	public HierarchyBox(ACMClassEnums classType, double x, double y)
	{
		println("mandatory constructor working");
		this.frame = new GRect(
				x,
				y,
				//atPoint.getX(), 
				//atPoint.getY(),
				BOX_WIDTH,
				BOX_HEIGHT
		);
		
		this.label = new GLabel(
				classType.name,
				x + BOX_WIDTH / 3,
				y + BOX_HEIGHT / 3
				//atPoint.getX() + BOX_WIDTH / 3,
				//atPoint.getY() + BOX_HEIGHT / 3
		);
		
		//add(frame);
		
		
		
		//where am i adding this to the screen here or caller/main?
	}
	
	
	public void createParent(ACMClassEnums parent)
	{
		if (hasAParent) { return; }
		double x = frame.getX();
		double y = frame.getY() - BOX_HEIGHT - PADDING;
		GRect parentBox = new GRect(x,y,BOX_WIDTH, BOX_HEIGHT);
		
		double x1 = frame.getX() + BOX_WIDTH / 2;
		double y1 = frame.getY();
		double x2 = (parentBox.getX() + BOX_WIDTH) / 2;
		double y2 = parentBox.getY() + BOX_HEIGHT;
		GLine anchorLine = new GLine(x1,y1,x2,y2);
		
		add(parentBox);
		add(anchorLine);
		hasAParent = true;
	}
	
	
	public void createChildren(ACMClassEnums... children)
	{
		if (children.length == 0) { return; }
		//in case you want to append children to existing array
		//int i = this.children.length;
		int i = 0;
		for(ACMClassEnums child : children) {
			this.children[i] = child;
			i++;
		}
		
		double startPointX = (frame.getX() - PADDING - BOX_WIDTH) * -(this.children.length / 2);
		for (int j = 0; j < this.children.length; j++){
			double x;
			double y = frame.getY() + BOX_HEIGHT + PADDING;
			if (j == 0) { x = startPointX; }
			else if (j % 2 == 0) { x = startPointX + ((PADDING + BOX_WIDTH) * j); }
			else { x = startPointX - ((PADDING + BOX_WIDTH) * j); }
			GRect childBox = new GRect(x,y,BOX_WIDTH,BOX_HEIGHT);
			
			double x1 = (childBox.getX() + BOX_WIDTH) / 2;
			double y1 = childBox.getY();
			double x2= frame.getX() + BOX_WIDTH / 2;
			double y2 = frame.getY() + BOX_HEIGHT;
			GLine anchorLine= new GLine(x1,y1,x2,y2);
			
			add(childBox);
			add(anchorLine);
		}
	}
}
