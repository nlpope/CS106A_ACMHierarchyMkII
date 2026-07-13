import acm.program.*;
import acm.graphics.*;

public class HierarchyBox extends GraphicsProgram
{
	private static final int BOX_WIDTH = 30;
	private static final int BOX_HEIGHT = 15;
	private static final int PADDING = 20;
	private HierarchyBox[] children = {};
	private ACMClassEnums classType;
	private GPoint location;
	private GRect frame;
	private GPoint childAnchor;
	public GLabel label;
	
	public HierarchyBox(ACMClassEnums classType, GPoint atPoint)
	{
		this.classType = classType;
		this.location = atPoint;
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
		
		this.childAnchor = new GPoint(
				frame.getX() + BOX_WIDTH / 2,
				frame.getY() + BOX_HEIGHT
		);
	}
	
	
	public void createChildren(ACMClassEnums... children)
	{
		for (int i = 0; i < children.length; i++){
			if (children.length == 0) { return; }
			int divisor = children.length;
			double X = location.getX();
			double Y = location.getY() + BOX_HEIGHT + PADDING;
			
			GPoint pt = new GPoint(0,0);
			HierarchyBox childBox = new HierarchyBox(children[i],pt);
			
			GLine childLine = new GLine(0,0,1,1);
			
			
			add(childBox);
			add(childLine);
			this.children[i] = childBox;
		}
	}
}
