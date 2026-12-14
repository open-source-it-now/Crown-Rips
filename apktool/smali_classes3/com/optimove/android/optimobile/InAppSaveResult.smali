.class Lcom/optimove/android/optimobile/InAppSaveResult;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field deletedIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field deliveredIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field inboxUpdated:Z

.field itemsToPresent:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/InAppMessage;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/InAppMessage;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppSaveResult;->itemsToPresent:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/optimove/android/optimobile/InAppSaveResult;->deliveredIds:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/optimove/android/optimobile/InAppSaveResult;->deletedIds:Ljava/util/List;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/optimove/android/optimobile/InAppSaveResult;->inboxUpdated:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method getDeletedIds()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppSaveResult;->deletedIds:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method getDeliveredIds()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppSaveResult;->deliveredIds:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method getItemsToPresent()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/InAppMessage;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppSaveResult;->itemsToPresent:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method wasInboxUpdated()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/optimove/android/optimobile/InAppSaveResult;->inboxUpdated:Z

    .line 2
    .line 3
    return p0
.end method
