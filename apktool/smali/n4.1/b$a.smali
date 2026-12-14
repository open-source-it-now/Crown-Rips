.class public final Ln4/b$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Ln4/a;

.field public final b:Ln4/a;


# direct methods
.method public constructor <init>(Ln4/a;Ln4/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln4/b$a;->a:Ln4/a;

    .line 5
    .line 6
    iput-object p2, p0, Ln4/b$a;->b:Ln4/a;

    .line 7
    .line 8
    return-void
.end method
