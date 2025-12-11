package com.demo.employeemanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TeamMemberDTO {
     
	private	Long projectId;
	private Long id;
	private Long employeeId;
	private String roleInProject;
}