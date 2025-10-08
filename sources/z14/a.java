package z14;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public long f441056b;

    /* renamed from: c, reason: collision with root package name */
    public int f441057c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f441058d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f441059e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f441060f;

    /* renamed from: a, reason: collision with root package name */
    public String f441055a = "";

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f441061g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f441062h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f441063i = new LinkedList();

    /* renamed from: j, reason: collision with root package name */
    public final LinkedList f441064j = new LinkedList();

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        a aVar = (a) obj;
        return this.f441056b == aVar.f441056b && this.f441061g.size() == aVar.f441061g.size() && this.f441059e == aVar.f441059e && this.f441058d == aVar.f441058d;
    }

    public String toString() {
        return "StoryGalleryComment(fromUser='" + this.f441055a + "', storyId=" + this.f441056b + ", commentType=" + this.f441057c + ", commentUser=null, isUnread=" + this.f441059e + ", commentList=" + this.f441061g + ')';
    }
}
