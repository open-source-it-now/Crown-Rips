.class public abstract LN/k0$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN/k0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "b"
.end annotation


# instance fields
.field a:LN/x0;

.field private final b:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LN/k0$b;->b:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LN/k0$b;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public abstract b(LN/k0;)V
.end method

.method public abstract c(LN/k0;)V
.end method

.method public abstract d(LN/x0;Ljava/util/List;)LN/x0;
.end method

.method public abstract e(LN/k0;LN/k0$a;)LN/k0$a;
.end method
