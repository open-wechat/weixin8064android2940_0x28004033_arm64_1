package ys1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.ui.DownloadUpdateDescView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DownloadUpdateDescView f439204d;

    public x(DownloadUpdateDescView downloadUpdateDescView) {
        this.f439204d = downloadUpdateDescView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/ui/DownloadUpdateDescView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        DownloadUpdateDescView downloadUpdateDescView = this.f439204d;
        if (downloadUpdateDescView.f92012e.getText().equals(downloadUpdateDescView.getResources().getString(R.string.c5v))) {
            downloadUpdateDescView.f92011d.setMaxLines(Integer.MAX_VALUE);
            downloadUpdateDescView.f92011d.setText(downloadUpdateDescView.f92013f.f91950k);
            downloadUpdateDescView.f92012e.setText(R.string.hfw);
        } else {
            downloadUpdateDescView.f92011d.setMaxLines(2);
            downloadUpdateDescView.f92012e.setText(R.string.c5v);
            downloadUpdateDescView.f92011d.post(new y(downloadUpdateDescView));
        }
        vs1.a.b(10, 1003, 0, 2, downloadUpdateDescView.f92013f.f91945f, "", "");
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/DownloadUpdateDescView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
