package ys1;

import android.text.Layout;
import android.text.TextPaint;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.ui.DownloadUpdateDescView;

/* loaded from: classes9.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ DownloadUpdateDescView f439206d;

    public y(DownloadUpdateDescView downloadUpdateDescView) {
        this.f439206d = downloadUpdateDescView;
    }

    @Override // java.lang.Runnable
    public void run() {
        DownloadUpdateDescView downloadUpdateDescView = this.f439206d;
        int lineCount = downloadUpdateDescView.f92011d.getLineCount();
        if (lineCount > 2) {
            return;
        }
        Layout layout = downloadUpdateDescView.f92011d.getLayout();
        TextPaint paint = downloadUpdateDescView.f92011d.getPaint();
        if (layout == null || lineCount <= 0 || layout.getEllipsisCount(lineCount - 1) <= 0) {
            return;
        }
        int lineEnd = layout.getLineEnd(0);
        String string = downloadUpdateDescView.f92011d.getText().toString();
        String strSubstring = string.substring(lineEnd, lineEnd * 2);
        int iMeasureText = (int) paint.measureText(strSubstring);
        int iMeasureText2 = (int) paint.measureText(".");
        int iMeasureText3 = (int) paint.measureText(downloadUpdateDescView.getResources().getString(R.string.c5v));
        while (iMeasureText + (iMeasureText2 * 3) + iMeasureText3 > layout.getEllipsizedWidth() && strSubstring.length() > 0) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            iMeasureText = (int) paint.measureText(strSubstring);
        }
        downloadUpdateDescView.f92011d.setText(string.substring(0, lineEnd) + strSubstring + "...");
        downloadUpdateDescView.f92012e.setVisibility(0);
    }
}
