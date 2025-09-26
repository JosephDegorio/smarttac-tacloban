package smarttac.pagescom.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_historypage{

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
views.get("pnlnothingtoshow").vw.setTop((int)((views.get("lblheader1").vw.getTop() + views.get("lblheader1").vw.getHeight())+(12d / 100 * height)));
views.get("pnlnothingtoshow").vw.setLeft((int)((0d * scale)));
views.get("pnlnothingtoshow").vw.setWidth((int)((100d / 100 * width)));
views.get("pnlnothingtoshow").vw.setHeight((int)((40d / 100 * height)));
views.get("lblicon").vw.setTop((int)((5d / 100 * height)));
views.get("lblicon").vw.setLeft((int)((50d / 100 * width)-(8d / 100 * width)));
views.get("lblicon").vw.setWidth((int)((16d / 100 * width)));
views.get("lblicon").vw.setHeight((int)((views.get("lblicon").vw.getWidth())));
views.get("lblsubmitinq").vw.setTop((int)((views.get("lblicon").vw.getTop() + views.get("lblicon").vw.getHeight())+(4d * scale)));
views.get("lblsubmitinq").vw.setLeft((int)((6d / 100 * width)));
//BA.debugLineNum = 27;BA.debugLine="lblsubmitInq.Width = 100%x - 12%x"[historypage/General script]
views.get("lblsubmitinq").vw.setWidth((int)((100d / 100 * width)-(12d / 100 * width)));
//BA.debugLineNum = 28;BA.debugLine="lblsubmitInq.Height = 14%y"[historypage/General script]
views.get("lblsubmitinq").vw.setHeight((int)((14d / 100 * height)));

}
}