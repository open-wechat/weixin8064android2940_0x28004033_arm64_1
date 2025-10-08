package yv2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.model.GameTabData;
import com.tencent.mm.plugin.game.model.z2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class c extends BaseAdapter {

    /* renamed from: d */
    public final Context f440013d;

    /* renamed from: e */
    public GameTabData f440014e;

    /* renamed from: f */
    public String f440015f;

    public c(Context context) {
        this.f440013d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        GameTabData gameTabData = this.f440014e;
        if (gameTabData == null) {
            return 0;
        }
        return ((ArrayList) gameTabData.a()).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (GameTabData.TabItem) ((ArrayList) this.f440014e.a()).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f440013d).inflate(R.layout.bhx, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.avt);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.avq);
        GameTabData.TabItem tabItem = (GameTabData.TabItem) ((ArrayList) this.f440014e.a()).get(i16);
        if (tabItem != null) {
            textView.setText(tabItem.f131727e);
            String str = this.f440015f;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            if (str.equalsIgnoreCase(tabItem.f131726d)) {
                if (!x8.K0(tabItem.f131734o)) {
                    String str2 = z2.f132134f + rj.k.g(tabItem.f131734o.getBytes());
                    wu0.f fVar = new wu0.f();
                    fVar.f417281b = true;
                    fVar.f417285f = str2;
                    vu0.a.b().h(tabItem.f131734o, imageView, fVar.a());
                }
            } else if (!x8.K0(tabItem.f131733n)) {
                String str3 = z2.f132134f + rj.k.g(tabItem.f131733n.getBytes());
                wu0.f fVar2 = new wu0.f();
                fVar2.f417281b = true;
                fVar2.f417285f = str3;
                vu0.a.b().h(tabItem.f131733n, imageView, fVar2.a());
            }
        }
        viewInflate.setTag(tabItem);
        return viewInflate;
    }
}
