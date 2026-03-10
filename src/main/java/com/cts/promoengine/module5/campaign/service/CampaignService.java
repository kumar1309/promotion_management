package com.cts.promoengine.module5.campaign.service;

import com.cts.promoengine.common.enums.ApprovalStatus;
import com.cts.promoengine.common.enums.ReferenceType;
import com.cts.promoengine.common.exception.ResourceNotFoundException;
import com.cts.promoengine.module2.catalog.entity.Category;
import com.cts.promoengine.module2.catalog.entity.Product;
import com.cts.promoengine.module2.catalog.repository.CategoryRepository;
import com.cts.promoengine.module2.catalog.repository.ProductRepository;
import com.cts.promoengine.module5.campaign.dto.CreateCampaignRequest;
import com.cts.promoengine.module5.campaign.entity.Campaign;
import com.cts.promoengine.module5.campaign.entity.CampaignCategory;
import com.cts.promoengine.module5.campaign.entity.CampaignProduct;
import com.cts.promoengine.module5.campaign.repository.CampaignCategoryRepository;
import com.cts.promoengine.module5.campaign.repository.CampaignProductRepository;
import com.cts.promoengine.module5.campaign.repository.CampaignRepository;
import com.cts.promoengine.module8.notification.service.NotificationService;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CampaignService {

    private final CampaignRepository campaignRepository;
    private final CampaignProductRepository campaignProductRepository;
    private final CampaignCategoryRepository campaignCategoryRepository;
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final NotificationService notificationService;

    public Campaign create(CreateCampaignRequest request, Long createdBy) {
        Campaign campaign = new Campaign();
        campaign.setCampaignName(request.getCampaignName());
        campaign.setDescription(request.getDescription());
        campaign.setMinAge(request.getMinAge());
        campaign.setMaxAge(request.getMaxAge());
        campaign.setDiscountType(request.getDiscountType());
        campaign.setAmount(request.getAmount());
        campaign.setStartDate(request.getStartDate());
        campaign.setEndDate(request.getEndDate());
        campaign.setStatus(ApprovalStatus.PENDING);
        campaign.setCreatedBy(createdBy);
        Campaign saved = campaignRepository.save(campaign);

        if (request.getProductIds() != null) {
            for (Long productId : request.getProductIds()) {
                Product product = productRepository.findById(productId)
                        .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
                CampaignProduct link = new CampaignProduct();
                link.setCampaign(saved);
                link.setProduct(product);
                campaignProductRepository.save(link);
            }
        }

        if (request.getCategoryIds() != null) {
            for (Long categoryId : request.getCategoryIds()) {
                Category category = categoryRepository.findById(categoryId)
                        .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
                CampaignCategory link = new CampaignCategory();
                link.setCampaign(saved);
                link.setCategory(category);
                campaignCategoryRepository.save(link);
            }
        }

        notificationService.notifyStoreManagers("Campaign pending approval: " + saved.getCampaignName(), ReferenceType.CAMPAIGN, createdBy);
        return saved;
    }

    public Campaign approveOrReject(Long id, ApprovalStatus status) {
        Campaign campaign = campaignRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Campaign not found"));
        campaign.setStatus(status);
        return campaignRepository.save(campaign);
    }

    public List<Campaign> activeByAge(Integer age) {
        LocalDate today = LocalDate.now();
        return campaignRepository.findByStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                ApprovalStatus.APPROVED, today, today)
                .stream()
                .filter(c -> age >= c.getMinAge() && age <= c.getMaxAge())
                .toList();
    }

    public List<Campaign> all() {
        return campaignRepository.findAll();
    }
}
