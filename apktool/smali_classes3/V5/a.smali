.class public LV5/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private a:Ljava/lang/String;

.field private b:[LV5/c;


# direct methods
.method public constructor <init>(Ljava/lang/String;[LV5/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV5/a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LV5/a;->b:[LV5/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()[LV5/c;
    .locals 0

    .line 1
    iget-object p0, p0, LV5/a;->b:[LV5/c;

    .line 2
    .line 3
    return-object p0
.end method
