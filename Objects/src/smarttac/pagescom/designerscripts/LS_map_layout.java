package smarttac.pagescom.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_map_layout{

public static void LS_general(anywheresoftware.b4a.BA ba, android.view.View parent, anywheresoftware.b4a.keywords.LayoutValues lv, java.util.Map props,
java.util.Map<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) throws Exception {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("mapfragment1").vw.setTop((int)((0d * scale)));
views.get("mapfragment1").vw.setLeft((int)((0d * scale)));
views.get("mapfragment1").vw.setWidth((int)((100d / 100 * width)));
views.get("mapfragment1").vw.setHeight((int)((100d / 100 * height)));
views.get("btnback").vw.setTop((int)((views.get("mapfragment1").vw.getTop() + views.get("mapfragment1").vw.getHeight())));
views.get("btnback").vw.setLeft((int)((0d * scale)));
views.get("btnback").vw.setWidth((int)((100d / 100 * width)));
views.get("btnback").vw.setHeight((int)((6d / 100 * height)));

}
}