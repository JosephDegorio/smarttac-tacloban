package smarttac.pagescom.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_newsupdatepage{

public static void LS_general(anywheresoftware.b4a.BA ba, android.view.View parent, anywheresoftware.b4a.keywords.LayoutValues lv, java.util.Map props,
java.util.Map<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) throws Exception {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("pnl1").vw.setTop((int)((0d * scale)));
views.get("pnl1").vw.setLeft((int)((0d * scale)));
views.get("pnl1").vw.setWidth((int)((100d / 100 * width)));
views.get("pnl1").vw.setHeight((int)((100d / 100 * height)-(views.get("as_tabmenuadvanced1").vw.getHeight())));
views.get("lblheader1").vw.setTop((int)((1d / 100 * height)));
views.get("lblheader1").vw.setLeft((int)((1d / 100 * width)));
views.get("lblheader1").vw.setWidth((int)((100d / 100 * width)-(4d * scale)));
views.get("lblheader1").vw.setHeight((int)((6.5d / 100 * height)));
views.get("pnlsercererror").vw.setTop((int)((views.get("lblheader1").vw.getTop() + views.get("lblheader1").vw.getHeight())+(3d / 100 * height)));
views.get("pnlsercererror").vw.setLeft((int)(0-(1d / 100 * width)));
views.get("pnlsercererror").vw.setWidth((int)((102d / 100 * width)));
views.get("pnlsercererror").vw.setHeight((int)((5.5d / 100 * height)));
views.get("lblerrorserver").vw.setTop((int)((0d * scale)));
views.get("lblerrorserver").vw.setLeft((int)((0d * scale)));
views.get("lblerrorserver").vw.setWidth((int)((101d / 100 * width)));
views.get("lblerrorserver").vw.setHeight((int)((4d / 100 * height)));
views.get("pnllblandswitch").vw.setTop((int)((views.get("pnlsercererror").vw.getTop() + views.get("pnlsercererror").vw.getHeight())));
views.get("pnllblandswitch").vw.setLeft((int)(0-(1d / 100 * width)));
views.get("pnllblandswitch").vw.setWidth((int)((102d / 100 * width)));
views.get("pnllblandswitch").vw.setHeight((int)((5.5d / 100 * height)));
views.get("lblshowactive").vw.setTop((int)((0d * scale)));
views.get("lblshowactive").vw.setLeft((int)((1.5d / 100 * width)));
views.get("lblshowactive").vw.setWidth((int)((80d / 100 * width)));
views.get("lblshowactive").vw.setHeight((int)((4d / 100 * height)));
views.get("b4xswitch1").vw.setTop((int)((3d * scale)));
views.get("b4xswitch1").vw.setLeft((int)((views.get("lblshowactive").vw.getLeft() + views.get("lblshowactive").vw.getWidth())));
views.get("b4xswitch1").vw.setWidth((int)((30d / 100 * width)));
views.get("b4xswitch1").vw.setHeight((int)((4d / 100 * height)));
views.get("pnlsnonewsyet").vw.setTop((int)((views.get("pnllblandswitch").vw.getTop() + views.get("pnllblandswitch").vw.getHeight())-(2d * scale)));
views.get("pnlsnonewsyet").vw.setLeft((int)((0d * scale)));
views.get("pnlsnonewsyet").vw.setWidth((int)((100d / 100 * width)));
views.get("pnlsnonewsyet").vw.setHeight((int)((30d / 100 * height)));
views.get("lbliconnonews").vw.setTop((int)((2d / 100 * height)));
views.get("lbliconnonews").vw.setLeft((int)((50d / 100 * width)-(10d / 100 * width)));
views.get("lbliconnonews").vw.setWidth((int)((20d / 100 * width)));
views.get("lbliconnonews").vw.setHeight((int)((views.get("lbliconnonews").vw.getWidth())));
views.get("lblnonewupdate").vw.setTop((int)((views.get("lbliconnonews").vw.getTop() + views.get("lbliconnonews").vw.getHeight())+(1d / 100 * height)));
views.get("lblnonewupdate").vw.setLeft((int)((10d / 100 * width)));
views.get("lblnonewupdate").vw.setWidth((int)((80d / 100 * width)));
views.get("lblnonewupdate").vw.setHeight((int)((4d / 100 * height)));
views.get("lblnoupdatesyet").vw.setTop((int)((views.get("lblnonewupdate").vw.getTop() + views.get("lblnonewupdate").vw.getHeight())+(6d * scale)));
views.get("lblnoupdatesyet").vw.setLeft((int)((6d / 100 * width)));
views.get("lblnoupdatesyet").vw.setWidth((int)((100d / 100 * width)-(12d / 100 * width)));
views.get("lblnoupdatesyet").vw.setHeight((int)((5d / 100 * height)));

}
}