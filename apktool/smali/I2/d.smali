.class public final LI2/d;
.super Ljava/lang/Exception;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/d$a;
    }
.end annotation


# static fields
.field public static final c:LI2/d$a;


# instance fields
.field private final a:Ljava/lang/Integer;

.field private final b:Lokhttp3/Headers;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LI2/d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LI2/d$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LI2/d;->c:LI2/d$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/Integer;Lokhttp3/Headers;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI2/d;->a:Ljava/lang/Integer;

    .line 5
    .line 6
    iput-object p2, p0, LI2/d;->b:Lokhttp3/Headers;

    .line 7
    .line 8
    return-void
.end method
