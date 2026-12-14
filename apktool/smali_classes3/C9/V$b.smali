.class final LC9/V$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC9/V;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final a:LC9/d0;

.field private final b:LC9/v0;


# direct methods
.method public constructor <init>(LC9/d0;LC9/v0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC9/V$b;->a:LC9/d0;

    .line 5
    .line 6
    iput-object p2, p0, LC9/V$b;->b:LC9/v0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()LC9/d0;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/V$b;->a:LC9/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()LC9/v0;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/V$b;->b:LC9/v0;

    .line 2
    .line 3
    return-object p0
.end method
