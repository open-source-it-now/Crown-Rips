.class public final synthetic Lv6/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS6/c;


# instance fields
.field public final synthetic a:LS6/c;

.field public final synthetic b:Lv6/f;


# direct methods
.method public synthetic constructor <init>(LS6/c;Lv6/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv6/e;->a:LS6/c;

    .line 5
    .line 6
    iput-object p2, p0, Lv6/e;->b:Lv6/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv6/e;->a:LS6/c;

    .line 2
    .line 3
    iget-object p0, p0, Lv6/e;->b:Lv6/f;

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, Lv6/f;->l(LS6/c;Lv6/f;Ljava/util/Map;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
