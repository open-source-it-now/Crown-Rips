.class public LV5/o$d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV5/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field private a:LV5/o$g;

.field private b:LV5/f;

.field final synthetic c:LV5/o;


# direct methods
.method public constructor <init>(LV5/o;LV5/o$g;LV5/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV5/o$d;->c:LV5/o;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LV5/o$d;->a:LV5/o$g;

    .line 7
    .line 8
    iput-object p3, p0, LV5/o$d;->b:LV5/f;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()LV5/f;
    .locals 0

    .line 1
    iget-object p0, p0, LV5/o$d;->b:LV5/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()LV5/o$g;
    .locals 0

    .line 1
    iget-object p0, p0, LV5/o$d;->a:LV5/o$g;

    .line 2
    .line 3
    return-object p0
.end method
