package smarttac.pagescom.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_sendreports{

public static void LS_general(anywheresoftware.b4a.BA ba, android.view.View parent, anywheresoftware.b4a.keywords.LayoutValues lv, java.util.Map props,
java.util.Map<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) throws Exception {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("pnl1").vw.setTop((int)((0d * scale)));
views.get("pnl1").vw.setLeft((int)((0d * scale)));
views.get("pnl1").vw.setWidth((int)((100d / 100 * width)));
views.get("pnl1").vw.setHeight((int)((100d / 100 * height)-(views.get("as_tabmenuadvanced1").vw.getHeight())));
views.get("lblheader1").vw.setTop((int)((1d / 100 * height)));
views.get("lblheader1").vw.setLeft((int)((1d / 100 * width)));
views.get("lblheader1").vw.setWidth((int)((100d / 100 * width)-(4d * scale)));
views.get("lblheader1").vw.setHeight((int)((6d / 100 * height)));
views.get("lblicon").vw.setTop((int)((42d / 100 * height)));
views.get("lblicon").vw.setLeft((int)((50d / 100 * width)-(8d / 100 * width)));
views.get("lblicon").vw.setWidth((int)((16d / 100 * width)));
views.get("lblicon").vw.setHeight((int)((views.get("lblicon").vw.getWidth())));
views.get("lblsubmitinq").vw.setTop((int)((views.get("lblicon").vw.getTop() + views.get("lblicon").vw.getHeight())+(4d * scale)));
views.get("lblsubmitinq").vw.setLeft((int)((6d / 100 * width)));
views.get("lblsubmitinq").vw.setWidth((int)((100d / 100 * width)-(12d / 100 * width)));
views.get("lblsubmitinq").vw.setHeight((int)((14d / 100 * height)));
views.get("btnemailsend").vw.setTop((int)((views.get("lblsubmitinq").vw.getTop() + views.get("lblsubmitinq").vw.getHeight())));
views.get("btnemailsend").vw.setLeft((int)((50d / 100 * width)-(40d / 100 * width)));
views.get("btnemailsend").vw.setWidth((int)((80d / 100 * width)));
views.get("btnemailsend").vw.setHeight((int)((5.5d / 100 * height)));

}
}