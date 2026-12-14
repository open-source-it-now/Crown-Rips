.class public final synthetic Lv6/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS6/c;


# instance fields
.field public final synthetic a:Lv6/f;

.field public final synthetic b:LS6/c;


# direct methods
.method public synthetic constructor <init>(Lv6/f;LS6/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv6/d;->a:Lv6/f;

    .line 5
    .line 6
    iput-object p2, p0, Lv6/d;->b:LS6/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv6/d;->a:Lv6/f;

    .line 2
    .line 3
    iget-object p0, p0, Lv6/d;->b:LS6/c;

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, Lv6/f;->i(Lv6/f;LS6/c;Ljava/util/Map;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
