package org.chenile.samples.bulkupload.process;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.chenile.orchestrator.process.api.ProcessManager;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.chenile.core.tenant.TenantScope;
import org.chenile.orchestrator.process.model.Process;
import org.chenile.orchestrator.process.utils.base.BatchServiceBase;
import org.chenile.samples.bulkupload.model.BulkUploadModels.BulkUploadProcessInput;
import org.springframework.stereotype.Service;

@Service
public class BulkUploadBatchService extends BatchServiceBase<BulkUploadProcessInput> {
	private final ObjectMapper objectMapper;
	private final ProcessManager processManager;
    private final TenantScope tenantScope;
    private final String tenant;

	public BulkUploadBatchService(ObjectMapper objectMapper,
            @Qualifier("_processStateEntityService_") ProcessManager processManager,
            TenantScope tenantScope, @Value("${bulk-upload.tenant:sample}") String tenant) {
		this.objectMapper = objectMapper;
		this.processManager = processManager;
        this.tenantScope = tenantScope;
        this.tenant = tenant;
	}


	public Process startUpload(BulkUploadProcessInput input) {
		Process process = new Process();
		process.id = input.uploadId();
        process.tenant = tenant;
		process.processType = "bulkUpload";
		try {
			process.input = objectMapper.writeValueAsString(input);
		} catch (Exception e) {
			throw new IllegalArgumentException("Unable to serialize bulk upload input", e);
		}
		return tenantScope.call(tenant, () -> processManager.create(process).getMutatedEntity());
	}
}
