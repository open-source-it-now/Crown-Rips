.class public abstract LC9/G;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LC9/I0;

.field private final b:Ljava/util/Set;

.field private final c:LC9/d0;


# direct methods
.method public constructor <init>(LC9/I0;Ljava/util/Set;LC9/d0;)V
    .locals 1

    .line 1
    const-string v0, "howThisTypeIsUsed"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LC9/G;->a:LC9/I0;

    .line 10
    .line 11
    iput-object p2, p0, LC9/G;->b:Ljava/util/Set;

    .line 12
    .line 13
    iput-object p3, p0, LC9/G;->c:LC9/d0;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public abstract a()LC9/d0;
.end method

.method public abstract b()LC9/I0;
.end method

.method public abstract c()Ljava/util/Set;
.end method

.method public abstract d(LL8/m0;)LC9/G;
.end method

.method public abstract hashCode()I
.end method
