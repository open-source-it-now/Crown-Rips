.class public final Lf4/l;
.super Lf4/o;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf4/l$a;
    }
.end annotation


# static fields
.field public static final r:Lf4/l$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lf4/l$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lf4/l$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lf4/l;->r:Lf4/l$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(IILandroid/view/KeyEvent;)V
    .locals 1

    .line 1
    const-string v0, "keyEvent"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2, p3}, Lf4/o;-><init>(IILandroid/view/KeyEvent;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public j()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "topKeyDown"

    .line 2
    .line 3
    return-object p0
.end method
