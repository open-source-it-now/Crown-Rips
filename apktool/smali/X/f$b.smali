.class abstract LX/f$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# static fields
.field static final a:Landroidx/datastore/preferences/protobuf/C;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Landroidx/datastore/preferences/protobuf/k0$b;->q:Landroidx/datastore/preferences/protobuf/k0$b;

    .line 2
    .line 3
    sget-object v1, Landroidx/datastore/preferences/protobuf/k0$b;->s:Landroidx/datastore/preferences/protobuf/k0$b;

    .line 4
    .line 5
    invoke-static {}, LX/h;->Z()LX/h;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, ""

    .line 10
    .line 11
    invoke-static {v0, v3, v1, v2}, Landroidx/datastore/preferences/protobuf/C;->d(Landroidx/datastore/preferences/protobuf/k0$b;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/k0$b;Ljava/lang/Object;)Landroidx/datastore/preferences/protobuf/C;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, LX/f$b;->a:Landroidx/datastore/preferences/protobuf/C;

    .line 16
    .line 17
    return-void
.end method
