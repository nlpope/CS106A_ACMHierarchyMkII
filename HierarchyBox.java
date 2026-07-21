import acm.program.*;
import acm.graphics.*;

public class HierarchyBox extends GraphicsProgram
{
	private static final int BOX_WIDTH = 30;
	private static final int BOX_HEIGHT = 15;
	private static final int PADDING = 20;
	private ACMClassEnums[] children = {};
	//private ACMClassEnums classType;
	private GPoint parentBoxFrameLocation;
	private GRect frame;
	private GPoint bottomAnchorPoint;
	private GPoint topAnchorPoint;
	public GLabel label;
	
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
		//ref top anchor
	}
	
	
	public void createChildren(ACMClassEnums... children)
	{
		//ref bottom anchor
		if (children.length == 0) { return; }
		int i = this.children.length;
		for(ACMClassEnums child : children) {
			this.children[i] = child;
			i++;
		}
		
		int spacingDivisor = this.children.length;
		//create the shape
		for (ACMClassEnums child : this.children) {
			//what am i persisting? the acmclassenums in an array
			//but what if I reboot, are the boxes getting drawn....
			//yeah cause the main program will always call createChildren
			//...not the user/client
			//how are the points persisted?
			//well og parent box gets a point passed to it
			//...then its children are drawn d(that)
			
			double x = parentBoxFrameLocation.getX();
			double y = parentBoxFrameLocation.getY() + BOX_HEIGHT + PADDING;
			GPoint pt = new GPoint(x,y);
		}
		
		
		for (int i = 0; i < children.length; i++){
			//if it's not empty and more children are added after some previous entry
			//look first for existing slots in array
			
			
			
			
			HierarchyBox childBox = new HierarchyBox(children[i],pt);
			
			GLine childLine = new GLine(0,0,1,1);
			
			
			add(childBox);
			add(childLine);
			this.children[i] = childBox;
		}
	}
}
