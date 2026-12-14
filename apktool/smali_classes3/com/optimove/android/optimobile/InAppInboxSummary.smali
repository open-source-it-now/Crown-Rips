.class public Lcom/optimove/android/optimobile/InAppInboxSummary;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final totalCount:I

.field private final unreadCount:I


# direct methods
.method constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/optimove/android/optimobile/InAppInboxSummary;->totalCount:I

    .line 5
    .line 6
    iput p2, p0, Lcom/optimove/android/optimobile/InAppInboxSummary;->unreadCount:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getTotalCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/optimove/android/optimobile/InAppInboxSummary;->totalCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getUnreadCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/optimove/android/optimobile/InAppInboxSummary;->unreadCount:I

    .line 2
    .line 3
    return p0
.end method
