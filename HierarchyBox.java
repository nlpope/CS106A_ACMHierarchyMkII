import acm.program.*;
import acm.graphics.*;

public class HierarchyBox extends GraphicsProgram
{
	private static final int BOX_WIDTH = 30;
	private static final int BOX_HEIGHT = 15;
	private static final int PADDING = 20;
	private ACMClassEnums[] children = {};
	//private ACMClassEnums classType;
	private GRect frame;
	private GPoint bottomAnchorPoint;
	private GPoint topAnchorPoint;
	public GLabel label;
	private boolean hasAParent = false;
	private boolean hasChildren = false;
	
	public HierarchyBox(ACMClassEnums classType, GPoint atPoint)
	{
		//this.classType = classType;
		this.parentBoxFrameLocation = atPoint;
		this.label = new GLabel(
				classType.name,
				atPoint.getX() + BOX_WIDTH / 3,
				atPoint.getY() + BOX_HEIGHT / 3
		);
		
		this.frame = new GRect(
				atPoint.getX(), 
				atPoint.getY(),
				BOX_WIDTH,
				BOX_HEIGHT
		);
		
		this.bottomAnchorPoint = new GPoint(
				frame.getX() + BOX_WIDTH / 2,
				frame.getY() + BOX_HEIGHT
		);
		
		this.topAnchorPoint = new GPoint(
				frame.getX() + BOX_WIDTH /2,
				frame.getY()
		);
	}
	
	
	public void createParent(ACMClassEnums parent)
	{
		if (hasAParent) { return; }
		double x = frame.getX();
		double y = frame.getY() - BOX_HEIGHT - PADDING;
		GRect parentBox = new GRect(x,y,BOX_WIDTH, BOX_HEIGHT);
		
		double x1 = (frame.getX() + BOX_WIDTH) / 2;
		double y1 = frame.getY();
		double x2 = (parentBox.getX() + BOX_WIDTH) / 2;
		double y2 = parentBox.getY() + BOX_HEIGHT + PADDING;
		GLine anchorLine = new GLine(x1,y1,x2,y2);
		
		add(parentBox);
		add(anchorLine);
		hasAParent = true;
	}
	
	
	public void createChildren(ACMClassEnums... children)
	{
		if (children.length == 0) { return; }
		//in case you want to append children to existing array
		int i = this.children.length;
		for(ACMClassEnums child : children) {
			this.children[i] = child;
			i++;
		}
		this.hasChildren = true;
		
		double startPointX = (frame.getX() - PADDING - BOX_WIDTH) * -(this.children.length / 2);
		
		for (int i = 1; i < this.children.length; i++){
			double x = frame.getX() + (PADDING * i) + BOX_WIDTH;
			double y = frame.getY() + BOX_HEIGHT + PADDING;
			GRect childBox = new GRect(x,y,BOX_WIDTH,BOX_HEIGHT);
			
			add(childBox);
			add(anchorLine);
		}
		/*
		for (ACMClassEnums child : this.children) {
			
			double x = (frame.getX() - PADDING - BOX_WIDTH);
			double y = frame.getY() + BOX_HEIGHT + PADDING;
			GRect childBox = new GRect(x,y,BOX_WIDTH,BOX_HEIGHT);
			
			add(childBox);
			add(anchorLine);
		}
		*/
		
		
		for (int i = 0; i < children.length; i++){
			//if it's not empty and more children are added after some previous entry
			//look first for existing slots in array
			
			
			
			
			HierarchyBox childBox = new HierarchyBox(children[i],pt);
			
			GLine childLine = new GLine(0,0,1,1);
			
			
			add(childBox);
			add(childLine);
		}
	}
}
