package smarttac.pagescom.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_logoutaccountpage{

public static void LS_general(anywheresoftware.b4a.BA ba, android.view.View parent, anywheresoftware.b4a.keywords.LayoutValues lv, java.util.Map props,
java.util.Map<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) throws Exception {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("pnl1").vw.setTop((int)((0d * scale)));
views.get("pnl1").vw.setLeft((int)((0d * scale)));
views.get("pnl1").vw.setWidth((int)((100d / 100 * width)));
views.get("pnl1").vw.setHeight((int)((100d / 100 * height)-(views.get("as_tabmenuadvanced1").vw.getHeight())));
views.get("lblheader1").vw.setTop((int)((1d / 100 * height)));
views.get("lblheader1").vw.setLeft((int)((1d / 100 * width)));
views.get("lblheader1").vw.setWidth((int)((100d / 100 * width)-(4d * scale)));
views.get("lblheader1").vw.setHeight((int)((6d / 100 * height)));
views.get("lblaccountname").vw.setTop((int)((views.get("lblheader1").vw.getTop() + views.get("lblheader1").vw.getHeight())+(3d / 100 * height)));
views.get("lblaccountname").vw.setLeft((int)((10d / 100 * width)));
views.get("lblaccountname").vw.setWidth((int)((80d / 100 * width)));
views.get("lblaccountname").vw.setHeight((int)((4d / 100 * height)));
views.get("lblemailaccnt").vw.setTop((int)((views.get("lblaccountname").vw.getTop() + views.get("lblaccountname").vw.getHeight())+(6d * scale)));
views.get("lblemailaccnt").vw.setLeft((int)((6d / 100 * width)));
views.get("lblemailaccnt").vw.setWidth((int)((100d / 100 * width)-(12d / 100 * width)));
views.get("lblemailaccnt").vw.setHeight((int)((5d / 100 * height)));
views.get("btnsignout").vw.setTop((int)((views.get("lblemailaccnt").vw.getTop() + views.get("lblemailaccnt").vw.getHeight())+(2d / 100 * height)));
views.get("btnsignout").vw.setLeft((int)((50d / 100 * width)-(40d / 100 * width)));
views.get("btnsignout").vw.setWidth((int)((80d / 100 * width)));
//BA.debugLineNum = 28;BA.debugLine="btnsignout.Height = 5.5%y"[logoutaccountpage/General script]
views.get("btnsignout").vw.setHeight((int)((5.5d / 100 * height)));

}
}