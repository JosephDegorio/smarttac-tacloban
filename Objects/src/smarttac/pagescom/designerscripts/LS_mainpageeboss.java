package smarttac.pagescom.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_mainpageeboss{

public static void LS_general(anywheresoftware.b4a.BA ba, android.view.View parent, anywheresoftware.b4a.keywords.LayoutValues lv, java.util.Map props,
java.util.Map<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) throws Exception {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("mpnl1").vw.setTop((int)((.5d / 100 * height)));
views.get("mpnl1").vw.setLeft((int)((1.5d / 100 * height)));
views.get("mpnl1").vw.setWidth((int)((100d / 100 * width)-(6d / 100 * width)));
views.get("mpnl1").vw.setHeight((int)((14.5d / 100 * height)));
views.get("lblheader1").vw.setTop((int)((4d / 100 * height)));
views.get("lblheader1").vw.setLeft((int)((4.5d / 100 * width)));
views.get("lblheader1").vw.setWidth((int)((65.5d / 100 * width)));
views.get("lblheader1").vw.setHeight((int)((3d / 100 * height)));
views.get("imglogo").vw.setTop((int)((2.3d / 100 * height)));
views.get("imglogo").vw.setLeft((int)((views.get("lblheader1").vw.getLeft() + views.get("lblheader1").vw.getWidth())));
views.get("imglogo").vw.setWidth((int)((20d / 100 * width)));
views.get("imglogo").vw.setHeight((int)((views.get("imglogo").vw.getWidth())));
views.get("lblheader2").vw.setTop((int)((views.get("lblheader1").vw.getTop() + views.get("lblheader1").vw.getHeight())+(1d / 100 * height)));
views.get("lblheader2").vw.setLeft((int)((4.5d / 100 * width)));
views.get("lblheader2").vw.setWidth((int)((80d / 100 * width)));
views.get("lblheader2").vw.setHeight((int)((2.5d / 100 * height)));
views.get("mpnl2").vw.setTop((int)((views.get("mpnl1").vw.getTop() + views.get("mpnl1").vw.getHeight())+(4d * scale)));
views.get("mpnl2").vw.setLeft((int)((1.5d / 100 * height)));
views.get("mpnl2").vw.setWidth((int)((100d / 100 * width)-(6d / 100 * width)));
views.get("mpnl2").vw.setHeight((int)((12d / 100 * height)));
views.get("lblprofile").vw.setTop((int)((3.5d / 100 * height)));
views.get("lblprofile").vw.setLeft((int)((4.5d / 100 * width)));
views.get("lblprofile").vw.setWidth((int)((11d / 100 * width)));
views.get("lblprofile").vw.setHeight((int)((views.get("lblprofile").vw.getWidth())));
views.get("lbl12").vw.setTop((int)((3d / 100 * height)));
views.get("lbl12").vw.setLeft((int)((views.get("lblprofile").vw.getLeft() + views.get("lblprofile").vw.getWidth())+(2d / 100 * width)));
views.get("lbl12").vw.setWidth((int)((66d / 100 * width)));
views.get("lbl12").vw.setHeight((int)((4d / 100 * height)));
views.get("lbl13").vw.setTop((int)((views.get("lbl12").vw.getTop() + views.get("lbl12").vw.getHeight())));
views.get("lbl13").vw.setLeft((int)((views.get("lblprofile").vw.getLeft() + views.get("lblprofile").vw.getWidth())+(2d / 100 * width)));
views.get("lbl13").vw.setWidth((int)((65d / 100 * width)));
views.get("lbl13").vw.setHeight((int)((7d / 100 * height)));
views.get("lblnotify").vw.setTop((int)((4d / 100 * height)));
views.get("lblnotify").vw.setLeft((int)((views.get("lbl12").vw.getLeft() + views.get("lbl12").vw.getWidth())-(4d * scale)));
views.get("lblnotify").vw.setWidth((int)((9d / 100 * width)));
views.get("lblnotify").vw.setHeight((int)((views.get("lblnotify").vw.getWidth())));
views.get("mpnl3").vw.setTop((int)((views.get("mpnl2").vw.getTop() + views.get("mpnl2").vw.getHeight())+(4d * scale)));
views.get("mpnl3").vw.setLeft((int)((1.5d / 100 * height)));
views.get("mpnl3").vw.setWidth((int)((100d / 100 * width)-(6d / 100 * width)));
views.get("mpnl3").vw.setHeight((int)((26d / 100 * height)));
views.get("pnlc1").vw.setTop((int)((1d / 100 * height)));
views.get("pnlc1").vw.setLeft((int)((4d / 100 * width)));
views.get("pnlc1").vw.setWidth((int)((14d / 100 * width)));
views.get("pnlc1").vw.setHeight((int)((views.get("pnlc1").vw.getWidth())));
views.get("lblbp").vw.setTop((int)((9d * scale)));
views.get("lblbp").vw.setLeft((int)((8d * scale)));
views.get("lblbp").vw.setWidth((int)((9d / 100 * width)));
//BA.debugLineNum = 61;BA.debugLine="lblbp.Height = lblbp.Width"[mainPageeBoss/General script]
views.get("lblbp").vw.setHeight((int)((views.get("lblbp").vw.getWidth())));
//BA.debugLineNum = 63;BA.debugLine="lblbp1.Top = pnlc1.Bottom+2dip"[mainPageeBoss/General script]
views.get("lblbp1").vw.setTop((int)((views.get("pnlc1").vw.getTop() + views.get("pnlc1").vw.getHeight())+(2d * scale)));
//BA.debugLineNum = 64;BA.debugLine="lblbp1.Left =2.5%x"[mainPageeBoss/General script]
views.get("lblbp1").vw.setLeft((int)((2.5d / 100 * width)));
//BA.debugLineNum = 65;BA.debugLine="lblbp1.Width = 15%x"[mainPageeBoss/General script]
views.get("lblbp1").vw.setWidth((int)((15d / 100 * width)));
//BA.debugLineNum = 66;BA.debugLine="lblbp1.Height = 5%y"[mainPageeBoss/General script]
views.get("lblbp1").vw.setHeight((int)((5d / 100 * height)));
//BA.debugLineNum = 68;BA.debugLine="pnlc2.Top = 1%y"[mainPageeBoss/General script]
views.get("pnlc2").vw.setTop((int)((1d / 100 * height)));
//BA.debugLineNum = 69;BA.debugLine="pnlc2.Left = pnlc1.Right + 10%x"[mainPageeBoss/General script]
views.get("pnlc2").vw.setLeft((int)((views.get("pnlc1").vw.getLeft() + views.get("pnlc1").vw.getWidth())+(10d / 100 * width)));
//BA.debugLineNum = 70;BA.debugLine="pnlc2.Width = 14%x"[mainPageeBoss/General script]
views.get("pnlc2").vw.setWidth((int)((14d / 100 * width)));
//BA.debugLineNum = 71;BA.debugLine="pnlc2.Height = pnlc2.Width"[mainPageeBoss/General script]
views.get("pnlc2").vw.setHeight((int)((views.get("pnlc2").vw.getWidth())));
//BA.debugLineNum = 73;BA.debugLine="lblsp.Top = 9dip"[mainPageeBoss/General script]
views.get("lblsp").vw.setTop((int)((9d * scale)));
//BA.debugLineNum = 74;BA.debugLine="lblsp.Left =8dip"[mainPageeBoss/General script]
views.get("lblsp").vw.setLeft((int)((8d * scale)));
//BA.debugLineNum = 75;BA.debugLine="lblsp.Width = 9%x"[mainPageeBoss/General script]
views.get("lblsp").vw.setWidth((int)((9d / 100 * width)));
//BA.debugLineNum = 76;BA.debugLine="lblsp.Height = lblsp.Width"[mainPageeBoss/General script]
views.get("lblsp").vw.setHeight((int)((views.get("lblsp").vw.getWidth())));
//BA.debugLineNum = 78;BA.debugLine="lblsp1.Top = pnlc2.Bottom+2dip"[mainPageeBoss/General script]
views.get("lblsp1").vw.setTop((int)((views.get("pnlc2").vw.getTop() + views.get("pnlc2").vw.getHeight())+(2d * scale)));
//BA.debugLineNum = 79;BA.debugLine="lblsp1.Left =pnlc2.Left-4dip"[mainPageeBoss/General script]
views.get("lblsp1").vw.setLeft((int)((views.get("pnlc2").vw.getLeft())-(4d * scale)));
//BA.debugLineNum = 80;BA.debugLine="lblsp1.Width = 15%x"[mainPageeBoss/General script]
views.get("lblsp1").vw.setWidth((int)((15d / 100 * width)));
//BA.debugLineNum = 81;BA.debugLine="lblsp1.Height = 5%y"[mainPageeBoss/General script]
views.get("lblsp1").vw.setHeight((int)((5d / 100 * height)));
//BA.debugLineNum = 84;BA.debugLine="pnlc3.Top = 1%y"[mainPageeBoss/General script]
views.get("pnlc3").vw.setTop((int)((1d / 100 * height)));
//BA.debugLineNum = 85;BA.debugLine="pnlc3.Left = pnlc2.Right + 10%x"[mainPageeBoss/General script]
views.get("pnlc3").vw.setLeft((int)((views.get("pnlc2").vw.getLeft() + views.get("pnlc2").vw.getWidth())+(10d / 100 * width)));
//BA.debugLineNum = 86;BA.debugLine="pnlc3.Width = 14%x"[mainPageeBoss/General script]
views.get("pnlc3").vw.setWidth((int)((14d / 100 * width)));
//BA.debugLineNum = 87;BA.debugLine="pnlc3.Height = pnlc3.Width"[mainPageeBoss/General script]
views.get("pnlc3").vw.setHeight((int)((views.get("pnlc3").vw.getWidth())));
//BA.debugLineNum = 89;BA.debugLine="lblrpt.Top = 9dip"[mainPageeBoss/General script]
views.get("lblrpt").vw.setTop((int)((9d * scale)));
//BA.debugLineNum = 90;BA.debugLine="lblrpt.Left =8dip"[mainPageeBoss/General script]
views.get("lblrpt").vw.setLeft((int)((8d * scale)));
//BA.debugLineNum = 91;BA.debugLine="lblrpt.Width = 9%x"[mainPageeBoss/General script]
views.get("lblrpt").vw.setWidth((int)((9d / 100 * width)));
//BA.debugLineNum = 92;BA.debugLine="lblrpt.Height = lblrpt.Width"[mainPageeBoss/General script]
views.get("lblrpt").vw.setHeight((int)((views.get("lblrpt").vw.getWidth())));
//BA.debugLineNum = 94;BA.debugLine="lblrpt1.Top = pnlc3.Bottom+2dip"[mainPageeBoss/General script]
views.get("lblrpt1").vw.setTop((int)((views.get("pnlc3").vw.getTop() + views.get("pnlc3").vw.getHeight())+(2d * scale)));
//BA.debugLineNum = 95;BA.debugLine="lblrpt1.Left =pnlc3.Left-9dip"[mainPageeBoss/General script]
views.get("lblrpt1").vw.setLeft((int)((views.get("pnlc3").vw.getLeft())-(9d * scale)));
//BA.debugLineNum = 96;BA.debugLine="lblrpt1.Width = 17%x"[mainPageeBoss/General script]
views.get("lblrpt1").vw.setWidth((int)((17d / 100 * width)));
//BA.debugLineNum = 97;BA.debugLine="lblrpt1.Height = 5%y"[mainPageeBoss/General script]
views.get("lblrpt1").vw.setHeight((int)((5d / 100 * height)));
//BA.debugLineNum = 100;BA.debugLine="pnlc4.Top = 1%y"[mainPageeBoss/General script]
views.get("pnlc4").vw.setTop((int)((1d / 100 * height)));
//BA.debugLineNum = 101;BA.debugLine="pnlc4.Left = pnlc3.Right + 10%x"[mainPageeBoss/General script]
views.get("pnlc4").vw.setLeft((int)((views.get("pnlc3").vw.getLeft() + views.get("pnlc3").vw.getWidth())+(10d / 100 * width)));
//BA.debugLineNum = 102;BA.debugLine="pnlc4.Width = 14%x"[mainPageeBoss/General script]
views.get("pnlc4").vw.setWidth((int)((14d / 100 * width)));
//BA.debugLineNum = 103;BA.debugLine="pnlc4.Height = pnlc4.Width"[mainPageeBoss/General script]
views.get("pnlc4").vw.setHeight((int)((views.get("pnlc4").vw.getWidth())));
//BA.debugLineNum = 105;BA.debugLine="lblhc.Top = 9dip"[mainPageeBoss/General script]
views.get("lblhc").vw.setTop((int)((9d * scale)));
//BA.debugLineNum = 106;BA.debugLine="lblhc.Left =8dip"[mainPageeBoss/General script]
views.get("lblhc").vw.setLeft((int)((8d * scale)));
//BA.debugLineNum = 107;BA.debugLine="lblhc.Width = 9%x"[mainPageeBoss/General script]
views.get("lblhc").vw.setWidth((int)((9d / 100 * width)));
//BA.debugLineNum = 108;BA.debugLine="lblhc.Height = lblhc.Width"[mainPageeBoss/General script]
views.get("lblhc").vw.setHeight((int)((views.get("lblhc").vw.getWidth())));
//BA.debugLineNum = 110;BA.debugLine="lblhc1.Top = pnlc4.Bottom+2dip"[mainPageeBoss/General script]
views.get("lblhc1").vw.setTop((int)((views.get("pnlc4").vw.getTop() + views.get("pnlc4").vw.getHeight())+(2d * scale)));
//BA.debugLineNum = 111;BA.debugLine="lblhc1.Left =pnlc4.Left-9dip"[mainPageeBoss/General script]
views.get("lblhc1").vw.setLeft((int)((views.get("pnlc4").vw.getLeft())-(9d * scale)));
//BA.debugLineNum = 112;BA.debugLine="lblhc1.Width = 17%x"[mainPageeBoss/General script]
views.get("lblhc1").vw.setWidth((int)((17d / 100 * width)));
//BA.debugLineNum = 113;BA.debugLine="lblhc1.Height = 5%y"[mainPageeBoss/General script]
views.get("lblhc1").vw.setHeight((int)((5d / 100 * height)));
//BA.debugLineNum = 115;BA.debugLine="imgleaders.Top = lblbp1.Bottom+4dip"[mainPageeBoss/General script]
views.get("imgleaders").vw.setTop((int)((views.get("lblbp1").vw.getTop() + views.get("lblbp1").vw.getHeight())+(4d * scale)));
//BA.debugLineNum = 116;BA.debugLine="imgleaders.Left = pnlc1.left -1%x"[mainPageeBoss/General script]
views.get("imgleaders").vw.setLeft((int)((views.get("pnlc1").vw.getLeft())-(1d / 100 * width)));
//BA.debugLineNum = 117;BA.debugLine="imgleaders.Width = pnlc1.Width + 3.5%x"[mainPageeBoss/General script]
views.get("imgleaders").vw.setWidth((int)((views.get("pnlc1").vw.getWidth())+(3.5d / 100 * width)));
//BA.debugLineNum = 118;BA.debugLine="imgleaders.Height = 11%y"[mainPageeBoss/General script]
views.get("imgleaders").vw.setHeight((int)((11d / 100 * height)));
//BA.debugLineNum = 120;BA.debugLine="lblmessageto.Top = lblbp1.Bottom"[mainPageeBoss/General script]
views.get("lblmessageto").vw.setTop((int)((views.get("lblbp1").vw.getTop() + views.get("lblbp1").vw.getHeight())));
//BA.debugLineNum = 121;BA.debugLine="lblmessageto.Left= imgleaders.right + 3.5%x"[mainPageeBoss/General script]
views.get("lblmessageto").vw.setLeft((int)((views.get("imgleaders").vw.getLeft() + views.get("imgleaders").vw.getWidth())+(3.5d / 100 * width)));
//BA.debugLineNum = 122;BA.debugLine="lblmessageto.Width = 50%x"[mainPageeBoss/General script]
views.get("lblmessageto").vw.setWidth((int)((50d / 100 * width)));
//BA.debugLineNum = 123;BA.debugLine="lblmessageto.Height= 3%y"[mainPageeBoss/General script]
views.get("lblmessageto").vw.setHeight((int)((3d / 100 * height)));
//BA.debugLineNum = 125;BA.debugLine="lblfastertacloban.Top = lblmessageto.Bottom + 2dip"[mainPageeBoss/General script]
views.get("lblfastertacloban").vw.setTop((int)((views.get("lblmessageto").vw.getTop() + views.get("lblmessageto").vw.getHeight())+(2d * scale)));
//BA.debugLineNum = 126;BA.debugLine="lblfastertacloban.Left= imgleaders.right + 3.5%x"[mainPageeBoss/General script]
views.get("lblfastertacloban").vw.setLeft((int)((views.get("imgleaders").vw.getLeft() + views.get("imgleaders").vw.getWidth())+(3.5d / 100 * width)));
//BA.debugLineNum = 127;BA.debugLine="lblfastertacloban.Width = 80%x"[mainPageeBoss/General script]
views.get("lblfastertacloban").vw.setWidth((int)((80d / 100 * width)));
//BA.debugLineNum = 128;BA.debugLine="lblfastertacloban.Height= 2.5%y"[mainPageeBoss/General script]
views.get("lblfastertacloban").vw.setHeight((int)((2.5d / 100 * height)));
//BA.debugLineNum = 130;BA.debugLine="btnreadmessage.Top = lblfastertacloban.Bottom + 5dip"[mainPageeBoss/General script]
views.get("btnreadmessage").vw.setTop((int)((views.get("lblfastertacloban").vw.getTop() + views.get("lblfastertacloban").vw.getHeight())+(5d * scale)));
//BA.debugLineNum = 131;BA.debugLine="btnreadmessage.Left= imgleaders.right + 3.5%x"[mainPageeBoss/General script]
views.get("btnreadmessage").vw.setLeft((int)((views.get("imgleaders").vw.getLeft() + views.get("imgleaders").vw.getWidth())+(3.5d / 100 * width)));
//BA.debugLineNum = 132;BA.debugLine="btnreadmessage.Width = 29%x"[mainPageeBoss/General script]
views.get("btnreadmessage").vw.setWidth((int)((29d / 100 * width)));
//BA.debugLineNum = 133;BA.debugLine="btnreadmessage.Height= 4.5%y"[mainPageeBoss/General script]
views.get("btnreadmessage").vw.setHeight((int)((4.5d / 100 * height)));
//BA.debugLineNum = 135;BA.debugLine="mpnl4.Top = mpnl3.Bottom+4dip"[mainPageeBoss/General script]
views.get("mpnl4").vw.setTop((int)((views.get("mpnl3").vw.getTop() + views.get("mpnl3").vw.getHeight())+(4d * scale)));
//BA.debugLineNum = 136;BA.debugLine="mpnl4.left = 1.5%y"[mainPageeBoss/General script]
views.get("mpnl4").vw.setLeft((int)((1.5d / 100 * height)));
//BA.debugLineNum = 137;BA.debugLine="mpnl4.Width= 100%x - 6%x"[mainPageeBoss/General script]
views.get("mpnl4").vw.setWidth((int)((100d / 100 * width)-(6d / 100 * width)));
//BA.debugLineNum = 138;BA.debugLine="mpnl4.Height = 22%y"[mainPageeBoss/General script]
views.get("mpnl4").vw.setHeight((int)((22d / 100 * height)));
//BA.debugLineNum = 140;BA.debugLine="mpnl5.Top = mpnl4.Bottom"[mainPageeBoss/General script]
views.get("mpnl5").vw.setTop((int)((views.get("mpnl4").vw.getTop() + views.get("mpnl4").vw.getHeight())));
//BA.debugLineNum = 141;BA.debugLine="mpnl5.left = 1.5%y"[mainPageeBoss/General script]
views.get("mpnl5").vw.setLeft((int)((1.5d / 100 * height)));
//BA.debugLineNum = 142;BA.debugLine="mpnl5.Width= 100%x"[mainPageeBoss/General script]
views.get("mpnl5").vw.setWidth((int)((100d / 100 * width)));
//BA.debugLineNum = 143;BA.debugLine="mpnl5.Height = 15.5%y"[mainPageeBoss/General script]
views.get("mpnl5").vw.setHeight((int)((15.5d / 100 * height)));
//BA.debugLineNum = 145;BA.debugLine="imagnpc.Top = 20dip"[mainPageeBoss/General script]
views.get("imagnpc").vw.setTop((int)((20d * scale)));
//BA.debugLineNum = 146;BA.debugLine="imagnpc.Left = 10dip"[mainPageeBoss/General script]
views.get("imagnpc").vw.setLeft((int)((10d * scale)));
//BA.debugLineNum = 147;BA.debugLine="imagnpc.Width = imgleaders.Width - 3.5%x"[mainPageeBoss/General script]
views.get("imagnpc").vw.setWidth((int)((views.get("imgleaders").vw.getWidth())-(3.5d / 100 * width)));
//BA.debugLineNum = 148;BA.debugLine="imagnpc.Height = imgleaders.Height - 3%x"[mainPageeBoss/General script]
views.get("imagnpc").vw.setHeight((int)((views.get("imgleaders").vw.getHeight())-(3d / 100 * width)));
//BA.debugLineNum = 150;BA.debugLine="lblnpcheader.Top = 10dip"[mainPageeBoss/General script]
views.get("lblnpcheader").vw.setTop((int)((10d * scale)));
//BA.debugLineNum = 151;BA.debugLine="lblnpcheader.Left= imagnpc.right + 3.5%x"[mainPageeBoss/General script]
views.get("lblnpcheader").vw.setLeft((int)((views.get("imagnpc").vw.getLeft() + views.get("imagnpc").vw.getWidth())+(3.5d / 100 * width)));
//BA.debugLineNum = 152;BA.debugLine="lblnpcheader.Width = 50%x"[mainPageeBoss/General script]
views.get("lblnpcheader").vw.setWidth((int)((50d / 100 * width)));
//BA.debugLineNum = 153;BA.debugLine="lblnpcheader.Height= 3%y"[mainPageeBoss/General script]
views.get("lblnpcheader").vw.setHeight((int)((3d / 100 * height)));
//BA.debugLineNum = 155;BA.debugLine="lblnpcheader2.Top = lblnpcheader.bottom"[mainPageeBoss/General script]
views.get("lblnpcheader2").vw.setTop((int)((views.get("lblnpcheader").vw.getTop() + views.get("lblnpcheader").vw.getHeight())));
//BA.debugLineNum = 156;BA.debugLine="lblnpcheader2.Left= imagnpc.right + 3.5%x"[mainPageeBoss/General script]
views.get("lblnpcheader2").vw.setLeft((int)((views.get("imagnpc").vw.getLeft() + views.get("imagnpc").vw.getWidth())+(3.5d / 100 * width)));
//BA.debugLineNum = 157;BA.debugLine="lblnpcheader2.Width = 70%x"[mainPageeBoss/General script]
views.get("lblnpcheader2").vw.setWidth((int)((70d / 100 * width)));
//BA.debugLineNum = 158;BA.debugLine="lblnpcheader2.Height= 9%y"[mainPageeBoss/General script]
views.get("lblnpcheader2").vw.setHeight((int)((9d / 100 * height)));
//BA.debugLineNum = 160;BA.debugLine="lbllinks.Top = 0dip"[mainPageeBoss/General script]
views.get("lbllinks").vw.setTop((int)((0d * scale)));
//BA.debugLineNum = 161;BA.debugLine="lbllinks.Left = 1dip"[mainPageeBoss/General script]
views.get("lbllinks").vw.setLeft((int)((1d * scale)));
//BA.debugLineNum = 162;BA.debugLine="lbllinks.Width = 40%x"[mainPageeBoss/General script]
views.get("lbllinks").vw.setWidth((int)((40d / 100 * width)));
//BA.debugLineNum = 163;BA.debugLine="lbllinks.Height = 4%y"[mainPageeBoss/General script]
views.get("lbllinks").vw.setHeight((int)((4d / 100 * height)));
//BA.debugLineNum = 165;BA.debugLine="AS_CardSlider1.Top = lbllinks.Bottom"[mainPageeBoss/General script]
views.get("as_cardslider1").vw.setTop((int)((views.get("lbllinks").vw.getTop() + views.get("lbllinks").vw.getHeight())));
//BA.debugLineNum = 166;BA.debugLine="AS_CardSlider1.Left = 1%x"[mainPageeBoss/General script]
views.get("as_cardslider1").vw.setLeft((int)((1d / 100 * width)));
//BA.debugLineNum = 167;BA.debugLine="AS_CardSlider1.Width = 100%x"[mainPageeBoss/General script]
views.get("as_cardslider1").vw.setWidth((int)((100d / 100 * width)));
//BA.debugLineNum = 168;BA.debugLine="AS_CardSlider1.Height = 19%y"[mainPageeBoss/General script]
views.get("as_cardslider1").vw.setHeight((int)((19d / 100 * height)));

}
}