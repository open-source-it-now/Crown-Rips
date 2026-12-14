.class Landroidx/datastore/preferences/protobuf/b0$c;
.super Landroidx/datastore/preferences/protobuf/b0$f;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/datastore/preferences/protobuf/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation


# instance fields
.field final synthetic b:Landroidx/datastore/preferences/protobuf/b0;


# direct methods
.method private constructor <init>(Landroidx/datastore/preferences/protobuf/b0;)V
    .locals 1

    .line 1
    iput-object p1, p0, Landroidx/datastore/preferences/protobuf/b0$c;->b:Landroidx/datastore/preferences/protobuf/b0;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroidx/datastore/preferences/protobuf/b0$f;-><init>(Landroidx/datastore/preferences/protobuf/b0;Landroidx/datastore/preferences/protobuf/b0$a;)V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/datastore/preferences/protobuf/b0;Landroidx/datastore/preferences/protobuf/b0$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Landroidx/datastore/preferences/protobuf/b0$c;-><init>(Landroidx/datastore/preferences/protobuf/b0;)V

    return-void
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 2

    .line 1
    new-instance v0, Landroidx/datastore/preferences/protobuf/b0$b;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/datastore/preferences/protobuf/b0$c;->b:Landroidx/datastore/preferences/protobuf/b0;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p0, v1}, Landroidx/datastore/preferences/protobuf/b0$b;-><init>(Landroidx/datastore/preferences/protobuf/b0;Landroidx/datastore/preferences/protobuf/b0$a;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method
