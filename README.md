# Autonomous Insurance Claims Processing Agent

## Overview
This project implements a lightweight insurance claims processing agent for handling FNOL (First Notice of Loss) documents.  
The agent extracts key claim details, identifies missing mandatory fields, classifies the claim, and routes it to the appropriate workflow based on predefined business rules.

The focus of this solution is on **core backend logic and decision-making**, not UI or heavy frameworks.

---

## Problem Statement
The objective of this assessment is to:
- Extract key fields from FNOL documents
- Identify missing or incomplete mandatory information
- Classify insurance claims
- Route claims to the correct processing workflow
- Provide a clear explanation for the routing decision

---

## Assessments Covered

### Assessment 1 – FNOL Field Extraction
- Extracts policy, incident, asset, and claim information
- Identifies missing mandatory fields
- Outputs structured JSON

### Assessment 2 – Claim Classification & Routing
- Applies rule-based routing logic
- Determines the appropriate workflow
- Provides reasoning for the routing decision
- Includes a Java-based implementation

---

## Fields Extracted

### Policy Information
- Policy Number  
- Policyholder Name  
- Policy Effective Dates  

### Incident Information
- Incident Date  
- Incident Time  
- Location  
- Description  

### Involved Parties
- Claimant  
- Third Parties  
- Contact Details  

### Asset Details
- Asset Type  
- Asset ID  
- Estimated Damage  

### Other Mandatory Fields
- Claim Type  
- Attachments  
- Initial Estimate  

---

## Routing Rules Implemented
- Estimated damage less than 25,000 → **Fast-track**
- Any mandatory field missing → **Manual Review**
- Description contains keywords such as *fraud*, *inconsistent*, or *staged* → **Investigation Flag**
- Claim type equals *Injury* → **Specialist Queue**

---

## Project Structure
